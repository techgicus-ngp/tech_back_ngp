package com.nagpurproperty.NagpurProperty.Controller;


import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.request.MarkedEngineerAttendanceRequest;
import com.nagpurproperty.NagpurProperty.DTO.EnginnerAttendanceDto.DateWiseAttendanceReportResponse;
import com.nagpurproperty.NagpurProperty.DTO.EnginnerAttendanceDto.EngineerAttendanceResponse;
import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.response.EngineerMonthlyAttendanceReportResponse;
import com.nagpurproperty.NagpurProperty.DTO.EnginnerAttendanceDto.EngineerAttendanceRequest;
import com.nagpurproperty.NagpurProperty.DTO.EnginnerAttendanceDto.MonthlyAttendanceReportDto;
import com.nagpurproperty.NagpurProperty.Security.MyUserDetails;
import com.nagpurproperty.NagpurProperty.Service.EngineerAttendanceService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/engineer")
public class EngineerAttendanceController {

    private final EngineerAttendanceService attendanceService;

    @Autowired
    public EngineerAttendanceController(EngineerAttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }


  // engineer morning check in with location and bike reading
    @PostMapping(value = "/check-in", consumes = {"multipart/form-data", "application/json"})
    @PreAuthorize("hasRole('Engineer')")
    public ResponseEntity<EngineerAttendanceResponse> checkIn(@Valid @RequestPart(value = "engineerAttendanceRequest",required = true)EngineerAttendanceRequest request,
                                                              @RequestPart(value = "bikeReadingPhoto",required = true) MultipartFile bikeReadingPhoto,
                                                              Authentication authentication) throws IOException {

        Long engineerId = ((MyUserDetails) authentication.getPrincipal()).getId();

        EngineerAttendanceResponse response = attendanceService.selfMarkedEngineerAttendanceCheckIn(request,engineerId,bikeReadingPhoto);

        log.info("response : "+response);
       return ResponseEntity.ok(response);

    }

    // engineer  check out data with location and bike reading
    @PostMapping(value = "/check-out", consumes = {"multipart/form-data", "application/json"})
    @PreAuthorize("hasRole('Engineer')")
    public ResponseEntity<EngineerAttendanceResponse> checkOut(@Valid @RequestPart(value = "checkOutRequest",required = true)EngineerAttendanceRequest request,
                                                               @RequestPart(value = "bikeReadingPhoto",required = true) MultipartFile bikeReadingPhoto,
                                                               Authentication authentication){
        Long engineerId = ((MyUserDetails) authentication.getPrincipal()).getId();

        try {
            return ResponseEntity.ok(attendanceService.selfMarkedEngineerCheckOut(engineerId,request,bikeReadingPhoto));
        } catch (IOException e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    @GetMapping("/{engineerId}/attendance")
    @PreAuthorize("hasAnyRole('Admin','SuperEngineer','Engineer')")
    public ResponseEntity<?> getMonthlyEngineerAttendance(@PathVariable Long engineerId,
                                                   @RequestParam Integer month,
                                                   @RequestParam Integer year){
       return ResponseEntity.ok(attendanceService.getEngineerMonthlyAttendance(engineerId,month,year));
    }


    @GetMapping("/attendance")
    @PreAuthorize("hasAnyRole('Admin','SuperEngineer')")
    public ResponseEntity<DateWiseAttendanceReportResponse> getDateWiseEngineerAttendanceReport(@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate date){

        LocalDate targetDate = (date != null)
                ? date
                : LocalDate.now(ZoneId.of("Asia/Kolkata"));

        return ResponseEntity.ok(attendanceService.getAttendancesByDate(targetDate));
    }


    @GetMapping("/monthly/attendance-report")
    @PreAuthorize("hasAnyRole('Admin','SuperEngineer')")
    public ResponseEntity<List<MonthlyAttendanceReportDto>> getAllEngineerMonthlyReport(@RequestParam int month,
                                                                                        @RequestParam int year){
        return ResponseEntity.ok(attendanceService.getAllEngineerMonthlyAttendanceReport(month,year));
    }


    /**
     * GET /api/engineer/attendance?date=2025-03-15
     * Returns attendance list for a date (existing or fresh engineer list).
     */
//    @GetMapping("/attendance")
//    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer')")
//    public ResponseEntity<List<EngineerAttendanceResponse>> getEngineerAttendance(
//            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
//        return ResponseEntity.ok(attendanceService.getEngineerAttendance(date));
//    }
//
//    /**
//     * POST /api/engineer/attendance/mark
//     * Marks or updates attendance for the given date.
//     */
//    @PostMapping("/attendance/mark")
//    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer')")
//    public ResponseEntity<List<EngineerAttendanceResponse>> markAttendance(
//            @RequestBody MarkedEngineerAttendanceRequest request) {
//        return ResponseEntity.ok(attendanceService.markAttendance(request));
//    }
//
//    /**
//     * GET /api/engineer/attendance/monthly-report?monthStartDate=2025-03-01
//     * Generates monthly attendance summary for all engineers.
//     */
//    @GetMapping("/attendance/monthly-report")
//    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer')")
//    public ResponseEntity<List<EngineerMonthlyAttendanceReportResponse>> getMonthlyReport(
//            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate monthStartDate) {
//        return ResponseEntity.ok(attendanceService.getMonthlyReport(monthStartDate));
//    }



}
