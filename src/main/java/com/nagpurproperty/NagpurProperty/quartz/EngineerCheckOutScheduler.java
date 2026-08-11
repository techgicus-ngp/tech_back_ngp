package com.nagpurproperty.NagpurProperty.quartz;

import com.nagpurproperty.NagpurProperty.Entity.EngineerAttendance;
import com.nagpurproperty.NagpurProperty.Repository.EngineerAttendanceRepository;
import com.nagpurproperty.NagpurProperty.Service.EngineerAttendanceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;


@Service
@RequiredArgsConstructor
@Slf4j
public class EngineerCheckOutScheduler {

    private final EngineerAttendanceRepository attendanceRepository;

    // In your AttendanceService — top of the class

    @Value("${attendance.fullDayMinutes:540}")   // 9 hours  = 9 * 60
    private int fullDayMinutes;

    @Value("${attendance.halfDayMinutes:270}")   // 4.5 hours = 4.5 * 60
    private int halfDayMinutes;

    @Scheduled(cron = "0 59 23 * * *", zone = "Asia/Kolkata") // 11:59 PM
    public void autoCheckOutMidnight() {

        LocalDate today = LocalDate.now(ZoneId.of("Asia/Kolkata"));
        LocalDateTime cutoff = today.atTime(23, 59);

        List<EngineerAttendance> unclosed = attendanceRepository
                .findByAttendanceDateAndCheckOutTimeIsNull(today);

        for (EngineerAttendance attendance : unclosed) {
            long workedMinutes = Duration.between(attendance.getCheckInTime(), cutoff).toMinutes();
            EngineerAttendance.EngineerAttendanceStatus finalStatus = resolveCheckOutStatus(attendance.getAttendanceStatus(), workedMinutes);

            attendance.setCheckOutTime(cutoff);
            attendance.setWorkedMinutes(workedMinutes);
            attendance.setAttendanceStatus(finalStatus);
            attendance.setAutoCheckOut(true); // admin can see who forgot
        }

        attendanceRepository.saveAll(unclosed);
        log.info("Midnight auto check-out completed for {} engineers", unclosed.size());
    }

    // =========================================================
//  CHECK-OUT STATUS RULES
//
//  HALF_DAY check-in  → always stays HALF_DAY (no upgrade)
//
//  PRESENT / LATE check-in:
//    workedMinutes >= 540 (9 hrs) → keep original status (PRESENT / LATE)
//    workedMinutes >= 270 (4.5 hrs) → downgrade to HALF_DAY
//    workedMinutes <  270           → downgrade to ABSENT
// =========================================================

    private EngineerAttendance.EngineerAttendanceStatus resolveCheckOutStatus(
            EngineerAttendance.EngineerAttendanceStatus checkInStatus,
            long workedMinutes) {

        // HALF_DAY is always final — staying late cannot upgrade it
        if (checkInStatus == EngineerAttendance.EngineerAttendanceStatus.HALF_DAY) {
            return EngineerAttendance.EngineerAttendanceStatus.HALF_DAY;
        }

        // PRESENT or LATE — check worked hours
        if (workedMinutes >= fullDayMinutes) {        // >= 540 min (9 hrs)
            return checkInStatus;                     // keep PRESENT or LATE
        } else if (workedMinutes >= halfDayMinutes) { // >= 270 min (4.5 hrs)
            return EngineerAttendance.EngineerAttendanceStatus.HALF_DAY;
        } else {
            return EngineerAttendance.EngineerAttendanceStatus.ABSENT;   // left too early
        }
    }
}
