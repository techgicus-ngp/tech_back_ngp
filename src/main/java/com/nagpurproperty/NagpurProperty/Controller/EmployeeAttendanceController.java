package com.nagpurproperty.NagpurProperty.Controller;


import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.request.GetEmployeeAttendanceRequest;
import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.request.MarkedEmpAttendanceRequest;
import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.AttendanceMarkResponse;
import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.EmployeeAttendanceResponse;
import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.MonthlyAttendanceReportDto;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.AttendanceStatus;
import com.nagpurproperty.NagpurProperty.Service.EmployeeAttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api")
public class EmployeeAttendanceController {

       private EmployeeAttendanceService employeeAttendanceService;

    @Autowired
    public EmployeeAttendanceController(EmployeeAttendanceService employeeAttendanceService) {
        this.employeeAttendanceService = employeeAttendanceService;
    }


    @PostMapping("/get/employee-attendance")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head')")
    public ResponseEntity<List<EmployeeAttendanceResponse>> getEmployeeAttendance(@RequestBody GetEmployeeAttendanceRequest getEmployeeAttendanceRequest){
        return ResponseEntity.ok(employeeAttendanceService
                .getEmployeeAttendance(getEmployeeAttendanceRequest.getDepartmentId(), LocalDate.parse(getEmployeeAttendanceRequest.getAttendanceDate())));
    }


    @PostMapping("/mark-employee-attendance")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head')")
    public ResponseEntity<List<EmployeeAttendanceResponse>> markedEmployeeAttendance(@RequestBody MarkedEmpAttendanceRequest markedEmpAttendanceRequest){
        return ResponseEntity.ok(employeeAttendanceService.markedAttendance(markedEmpAttendanceRequest));
    }



    @GetMapping("/get/employee/monthly-report")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head')")
    public List<MonthlyAttendanceReportDto> getMonthlyEmployeeAttendanceReport(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate monthStartDate,
            @RequestParam Long departmentId
    ){
       return employeeAttendanceService.generateMontlyEmployeeAttendanceReport(monthStartDate,departmentId);
    }

    @PostMapping("/employee/self-mark")
    public ResponseEntity<AttendanceMarkResponse> selfMark(
            @RequestParam Long employeeId,   // later replace with JWT
            @RequestParam AttendanceStatus attendanceStatus) {

        return ResponseEntity.ok(employeeAttendanceService.selfMarkAttendance(employeeId,attendanceStatus));
    }

}