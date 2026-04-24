package com.nagpurproperty.NagpurProperty.Controller;


import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.MonthlyAttendanceReportDto;
import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.request.MarkedEngineerAttendanceRequest;
import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.response.EngineerAttendanceResponse;
import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.response.EngineerMonthlyAttendanceReportResponse;
import com.nagpurproperty.NagpurProperty.Service.EngineerAttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/engineer")
public class EngineerAttendanceController {

    private final EngineerAttendanceService attendanceService;

    @Autowired
    public EngineerAttendanceController(EngineerAttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    /**
     * GET /api/engineer/attendance?date=2025-03-15
     * Returns attendance list for a date (existing or fresh engineer list).
     */
    @GetMapping("/attendance")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer')")
    public ResponseEntity<List<EngineerAttendanceResponse>> getEngineerAttendance(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(attendanceService.getEngineerAttendance(date));
    }

    /**
     * POST /api/engineer/attendance/mark
     * Marks or updates attendance for the given date.
     */
    @PostMapping("/attendance/mark")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer')")
    public ResponseEntity<List<EngineerAttendanceResponse>> markAttendance(
            @RequestBody MarkedEngineerAttendanceRequest request) {
        return ResponseEntity.ok(attendanceService.markAttendance(request));
    }

    /**
     * GET /api/engineer/attendance/monthly-report?monthStartDate=2025-03-01
     * Generates monthly attendance summary for all engineers.
     */
    @GetMapping("/attendance/monthly-report")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer')")
    public ResponseEntity<List<EngineerMonthlyAttendanceReportResponse>> getMonthlyReport(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate monthStartDate) {
        return ResponseEntity.ok(attendanceService.getMonthlyReport(monthStartDate));
    }
}
