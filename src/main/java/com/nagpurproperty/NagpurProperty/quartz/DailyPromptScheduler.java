package com.nagpurproperty.NagpurProperty.quartz;


import com.nagpurproperty.NagpurProperty.Entity.DeviceToken;
import com.nagpurproperty.NagpurProperty.Repository.DeviceTokenRepository;
import com.nagpurproperty.NagpurProperty.Repository.EmployeeAttendanceRepository;
import com.nagpurproperty.NagpurProperty.Service.FirebaseMessagingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DailyPromptScheduler {

     private final DeviceTokenRepository deviceTokenRepository;

     private final EmployeeAttendanceRepository attendanceRepository;

     private final FirebaseMessagingService fcmService;

    @Scheduled(cron = "0 0 10 * * MON-SAT", zone = "Asia/Kolkata")
    public void sendDailyAttendancePrompt(){
        log.info("=== Daily attendance prompt scheduler started ===");

        LocalDate today = LocalDate.now();


        // Get only active employees with device token
        List<DeviceToken> tokens = deviceTokenRepository.findActiveEmployeeTokens();

        for (DeviceToken dt : tokens) {

            // Skip if already marked attendance today
            boolean alreadyMarked = attendanceRepository
                    .existsByEmployeeIdAndDate(dt.getOwnerId(), today);

            if (alreadyMarked) continue;

            fcmService.sendNotification(
                    dt.getFcmToken(),
                    "📋 Mark Your Attendance",
                    "Good morning! Please mark your attendance for today."
            );
//            fcmService.sendNotification(dt.getFcmToken(), Map.of(
//                    "type",   "ATTENDANCE_PROMPT",
//                    "date",   today.toString()
//            ));
        }
    }
}
