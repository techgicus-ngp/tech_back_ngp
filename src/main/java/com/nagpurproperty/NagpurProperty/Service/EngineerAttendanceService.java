package com.nagpurproperty.NagpurProperty.Service;


import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.DailyAttendanceDto;
import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.MonthlyAttendanceReportDto;
import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.request.MarkedEngineerAttendanceDetail;
import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.request.MarkedEngineerAttendanceRequest;
import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.response.EngineerAttendanceResponse;
import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.response.EngineerMonthlyAttendanceReportResponse;
import com.nagpurproperty.NagpurProperty.Entity.*;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.AttendanceStatus;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeStatus;
import com.nagpurproperty.NagpurProperty.Exception.AttendanceAlreadyMarkedException;
import com.nagpurproperty.NagpurProperty.Exception.HolidayException;
import com.nagpurproperty.NagpurProperty.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class EngineerAttendanceService {

    private final EngineerAttendanceSessionRepository sessionRepository;
    private final EngineerAttendanceRepository attendanceRepository;
    private final EngineerRepository engineerRepository;
    private final HolidayRepository holidayRepository;

    @Autowired
    public EngineerAttendanceService(EngineerAttendanceSessionRepository sessionRepository,
                                     EngineerAttendanceRepository attendanceRepository,
                                     EngineerRepository engineerRepository,
                                     HolidayRepository holidayRepository) {
        this.sessionRepository = sessionRepository;
        this.attendanceRepository = attendanceRepository;
        this.engineerRepository = engineerRepository;
        this.holidayRepository = holidayRepository;
    }

    /**
     * Returns the attendance list for a given date.
     * If attendance hasn't been marked yet, returns all eligible engineers with no status.
     */
    public List<EngineerAttendanceResponse> getEngineerAttendance(LocalDate attendanceDate) {

        if (holidayRepository.existsByDate(attendanceDate)) {
            throw new HolidayException("Attendance cannot be marked. " + attendanceDate + " is a holiday.");
        }

        Optional<EngineerAttendanceSession> session = sessionRepository.findByAttendanceDate(attendanceDate);

        if (session.isEmpty()) {
            // Return all working engineers who have joined on or before this date
            List<Engineer> engineers = engineerRepository
                    .findAllEligibleEngineersForAttendance(EmployeeStatus.WORKING, attendanceDate);

            return engineers.stream().map(eng -> {
                EngineerAttendanceResponse res = new EngineerAttendanceResponse();
                res.setEngineerId(eng.getId());
                res.setEngineerName(eng.getName());
                res.setDesignation(eng.getDesignation());
                res.setPhoneNumber(eng.getPhoneNumber());
                return res;
            }).toList();
        }

        // ── Session exists — sync any newly registered engineers ──────
        syncNewlyRegisteredEngineersIntoSession(session.get(), attendanceDate);


        return attendanceRepository
                .findAllByEngineerAttendanceSession_EngineerAttendanceSessionId(
                        session.get().getEngineerAttendanceSessionId())
                .stream()
                .map(ea -> {
                    EngineerAttendanceResponse res = new EngineerAttendanceResponse();
                    res.setEngineerId(ea.getEngineer().getId());
                    res.setEngineerName(ea.getEngineer().getName());
                    res.setDesignation(ea.getEngineer().getDesignation());
                    res.setPhoneNumber(ea.getEngineer().getPhoneNumber());
                    res.setAttendanceStatus(ea.getAttendanceStatus());
                    return res;
                }).toList();
    }

    /**
     * Marks or updates attendance for all engineers on a given date.
     * Engineers not included in the request are automatically marked ABSENT.
     */
    public List<EngineerAttendanceResponse> markAttendance(MarkedEngineerAttendanceRequest request) {

        try {
            Optional<EngineerAttendanceSession> existingSession =
                    sessionRepository.findByAttendanceDate(request.getAttendanceDate());

            Map<Long, AttendanceStatus> statusMap = request.getAttendanceDetails()
                    .stream()
                    .collect(Collectors.toMap(
                            MarkedEngineerAttendanceDetail::getEngineerId,
                            MarkedEngineerAttendanceDetail::getAttendanceStatus
                    ));

            if (existingSession.isEmpty()) {
                // Create new session
                EngineerAttendanceSession newSession = new EngineerAttendanceSession();
                newSession.setAttendanceDate(request.getAttendanceDate());
                newSession.setCreatedAt(LocalDateTime.now());
                newSession.setUpdatedAt(LocalDateTime.now());
                EngineerAttendanceSession savedSession = sessionRepository.save(newSession);

                List<Engineer> eligibleEngineers = engineerRepository
                        .findAllByEngineerStatusAndDateOfJoiningLessThanEqual(
                                EmployeeStatus.WORKING, request.getAttendanceDate());

                List<EngineerAttendance> attendances = eligibleEngineers.stream().map(eng -> {
                    EngineerAttendance ea = new EngineerAttendance();
                    ea.setEngineer(eng);
                    ea.setAttendanceStatus(statusMap.getOrDefault(eng.getId(), AttendanceStatus.ABSENT));
                    ea.setEngineerAttendanceSession(savedSession);
                    return ea;
                }).collect(Collectors.toList());

                return attendanceRepository.saveAll(attendances)
                        .stream()
                        .map(this::toResponse)
                        .toList();
            }

            // ── EXISTING SESSION ──────────────────────────────────────────
            // Sync newly registered engineers first before applying updates
            syncNewlyRegisteredEngineersIntoSession(
                    existingSession.get(), request.getAttendanceDate());

            // Update existing session
            List<EngineerAttendance> existing =
                    attendanceRepository.findAllByEngineerAttendanceSession(existingSession.get());

            for (EngineerAttendance ea : existing) {
                AttendanceStatus newStatus = statusMap.get(ea.getEngineer().getId());
                if (newStatus != null) {
                    ea.setAttendanceStatus(newStatus);
                }
            }

            return attendanceRepository.saveAll(existing)
                    .stream()
                    .map(this::toResponse)
                    .toList();
        }
        catch (DataIntegrityViolationException exception){
            throw new AttendanceAlreadyMarkedException(
                    "Attendance for " + request.getAttendanceDate() +
                            " is already being marked by someone else. Please refresh and try again."
            );
        }
    }

    /**
     * Generates monthly attendance report for all engineers.
     * PRESENT = 1 day, HALF_DAY = 0.5 day, ABSENT = 0.
     */
    public List<EngineerMonthlyAttendanceReportResponse> getMonthlyReport(LocalDate monthStartDate) {
        LocalDate monthEndDate = monthStartDate.plusMonths(1);

        List<Engineer> engineers = engineerRepository
                .findAllEngineersActiveInMonth(monthStartDate, monthEndDate);

        // Fetch all holidays in this month once — reuse for all engineers
        // key: date → holiday name or just mark as HOLIDAY
        Set<LocalDate> holidayDates = holidayRepository
                .findAllByDateBetween(monthStartDate, monthEndDate.minusDays(1))
                .stream()
                .map(Holiday::getDate)
                .collect(Collectors.toSet());

        // Fetch ALL attendance records for this month in one query
        // Then group by engineerId for fast lookup
        // Map<engineerId, Map<date, AttendanceStatus>>
        Map<Long, Map<LocalDate, AttendanceStatus>> allAttendanceMap =
                buildAttendanceMap(engineers, monthStartDate, monthEndDate);

        // Month label e.g. "JANUARY 2026"
        String monthLabel = monthStartDate
                .format(DateTimeFormatter.ofPattern("MMMM yyyy"))
                .toUpperCase();

        return engineers.stream().map(eng -> {
            Map<LocalDate, AttendanceStatus> engineerAttendance =
                    allAttendanceMap.getOrDefault(eng.getId(), Collections.emptyMap());

            // Build full calendar — every day of the month
            List<DailyAttendanceDto> calendar = new ArrayList<>();

            int presentCount = 0;
            int halfDayCount = 0;
            int absentCount = 0;
            int markedDaysCount = 0;

            LocalDate cursor = monthStartDate;
            while (cursor.isBefore(monthEndDate)) {

                String dayName = cursor.getDayOfWeek().name(); // MONDAY, TUESDAY...
                boolean isSunday = cursor.getDayOfWeek() == DayOfWeek.SUNDAY;
                boolean isHoliday = holidayDates.contains(cursor);

                // Engineer not yet joined on this date
                boolean notYetJoined = cursor.isBefore(eng.getDateOfJoining());

                // Engineer already left on this date
                boolean alreadyLeft = eng.getLastWorkingDate() != null
                        && cursor.isAfter(eng.getLastWorkingDate());

                String typeOfDay;
                String statusLabel;

                if (notYetJoined || alreadyLeft) {
                    // Days before joining or after leaving → NOT APPLICABLE
                    typeOfDay = "NOT_APPLICABLE";
                    statusLabel = "NOT_APPLICABLE";

                } else if (isSunday) {
                    typeOfDay = "WEEK_OFF";
                    statusLabel = "WEEK_OFF";

                } else if (isHoliday) {
                    typeOfDay = "HOLIDAY";
                    statusLabel = "HOLIDAY";

                } else {
                    // Normal working day
                    typeOfDay = "WORKING_DAY";
                    AttendanceStatus status = engineerAttendance.get(cursor);

                    if (status == null) {
                        // Attendance session not created for this date yet
                        // Could be a future date or attendance not marked
                        statusLabel = cursor.isAfter(LocalDate.now())
                                ? "UPCOMING"
                                : "NOT_MARKED";
                    } else {
                        markedDaysCount++;
                        statusLabel = status.name(); // PRESENT / ABSENT / HALF_DAY

                        if (status == AttendanceStatus.PRESENT) presentCount++;
                        else if (status == AttendanceStatus.HALF_DAY) halfDayCount++;
                        else if (status == AttendanceStatus.ABSENT) absentCount++;
                    }
                }

                calendar.add(new DailyAttendanceDto(cursor, dayName, statusLabel, typeOfDay));
                cursor = cursor.plusDays(1);
            }


            EngineerMonthlyAttendanceReportResponse report =
                    new EngineerMonthlyAttendanceReportResponse();
            report.setEngineerId(eng.getId());
            report.setEngineerName(eng.getName());
            report.setDesignation(eng.getDesignation());
            report.setMonth(monthLabel);
            report.setAttendanceMarkedDays(markedDaysCount);
            report.setPresentDay(presentCount);
            report.setHalfDay(halfDayCount);
            report.setLeaves(absentCount);
            report.setAttendance(calendar);
            return report;

        }).toList();


    }

    // ─────────────────────────────────────────────────────────────────
    // KEY FIX: sync newly registered engineers into existing session
    //
    // Scenario: Attendance already marked for 2026-01-15 with 3 engineers.
    // Then a new engineer is registered with joinDate 2026-01-10.
    // Next time attendance is fetched/marked for 2026-01-15, this method
    // detects the new engineer is missing from the session and adds them
    // with ABSENT status (safe default — admin can update if needed).
    // ─────────────────────────────────────────────────────────────────
    private void syncNewlyRegisteredEngineersIntoSession(EngineerAttendanceSession session,
                                                         LocalDate attendanceDate) {
        // All engineers currently recorded in this session
        List<EngineerAttendance> currentAttendances =
                attendanceRepository.findAllByEngineerAttendanceSession(session);

        // Set of engineer IDs already in this session
        Set<Long> alreadyPresentIds = currentAttendances.stream()
                .map(ea -> ea.getEngineer().getId())
                .collect(Collectors.toSet());

        // All eligible engineers for this date
        List<Engineer> allEligible = engineerRepository
                .findAllEligibleEngineersForAttendance(
                        EmployeeStatus.WORKING, attendanceDate);

        // Find engineers who are eligible but NOT yet in the session
        List<Engineer> newEngineers = allEligible.stream()
                .filter(eng -> !alreadyPresentIds.contains(eng.getId()))
                .collect(Collectors.toList());

        // Nothing new to sync
        if (newEngineers.isEmpty()) {
            return;
        }

        // Add new engineers with ABSENT as safe default
        List<EngineerAttendance> newAttendances = newEngineers.stream()
                .map(eng -> {
                    EngineerAttendance ea = new EngineerAttendance();
                    ea.setEngineer(eng);
                    ea.setEngineerAttendanceSession(session);
                    ea.setAttendanceStatus(AttendanceStatus.ABSENT);
                    return ea;
                }).collect(Collectors.toList());

        attendanceRepository.saveAll(newAttendances);
    }

    // ─────────────────────────────────────────────────────────────────
    // Build attendance map for all engineers in one shot
    // Map<engineerId, Map<attendanceDate, AttendanceStatus>>
    // ─────────────────────────────────────────────────────────────────
    private Map<Long, Map<LocalDate, AttendanceStatus>> buildAttendanceMap(
            List<Engineer> engineers, LocalDate monthStart, LocalDate monthEnd) {

        Map<Long, Map<LocalDate, AttendanceStatus>> result = new HashMap<>();

        for (Engineer eng : engineers) {
            List<EngineerAttendance> records = attendanceRepository
                    .findAllByEngineerIdAndMonth(eng.getId(), monthStart, monthEnd);

            Map<LocalDate, AttendanceStatus> dateStatusMap = records.stream()
                    .collect(Collectors.toMap(
                            ea -> ea.getEngineerAttendanceSession().getAttendanceDate(),
                            EngineerAttendance::getAttendanceStatus
                    ));

            result.put(eng.getId(), dateStatusMap);
        }

        return result;
    }

    private EngineerAttendanceResponse toResponse(EngineerAttendance ea) {
        EngineerAttendanceResponse res = new EngineerAttendanceResponse();
        res.setEngineerId(ea.getEngineer().getId());
        res.setEngineerName(ea.getEngineer().getName());
        res.setDesignation(ea.getEngineer().getDesignation());
        res.setPhoneNumber(ea.getEngineer().getPhoneNumber());
        res.setAttendanceStatus(ea.getAttendanceStatus());
        return res;
    }
}