package com.nagpurproperty.NagpurProperty.Service;


import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.request.MarkedEngineerAttendanceDetail;
import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.request.MarkedEngineerAttendanceRequest;
import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.response.EngineerAttendanceResponse;
import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.response.EngineerMonthlyAttendanceReportResponse;
import com.nagpurproperty.NagpurProperty.Entity.*;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.AttendanceStatus;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeStatus;
import com.nagpurproperty.NagpurProperty.Exception.HolidayException;
import com.nagpurproperty.NagpurProperty.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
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

    /**
     * Generates monthly attendance report for all engineers.
     * PRESENT = 1 day, HALF_DAY = 0.5 day, ABSENT = 0.
     */
    public List<EngineerMonthlyAttendanceReportResponse> getMonthlyReport(LocalDate monthStartDate) {
        LocalDate monthEndDate = monthStartDate.plusMonths(1);

        List<Engineer> engineers = engineerRepository.findAllByEngineerStatus(EmployeeStatus.WORKING);

        return engineers.stream().map(eng -> {
            List<EngineerAttendance> records = attendanceRepository
                    .findAllByEngineerIdAndMonth(eng.getId(), monthStartDate, monthEndDate);

            int present = (int) records.stream()
                    .filter(r -> r.getAttendanceStatus() == AttendanceStatus.PRESENT).count();
            int absent = (int) records.stream()
                    .filter(r -> r.getAttendanceStatus() == AttendanceStatus.ABSENT).count();
            int halfDay = (int) records.stream()
                    .filter(r -> r.getAttendanceStatus() == AttendanceStatus.HALF_DAY).count();

            EngineerMonthlyAttendanceReportResponse report = new EngineerMonthlyAttendanceReportResponse();
            report.setEngineerId(eng.getId());
            report.setEngineerName(eng.getName());
            report.setDesignation(eng.getDesignation());
            report.setTotalPresent(present);
            report.setTotalAbsent(absent);
            report.setTotalHalfDay(halfDay);
            report.setTotalWorkingDays(records.size());
            return report;
        }).toList();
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