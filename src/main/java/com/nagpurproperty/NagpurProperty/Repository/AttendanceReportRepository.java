package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.MonthlyAttendanceReportDto;

import java.time.LocalDate;
import java.util.List;

public interface AttendanceReportRepository {
    List<MonthlyAttendanceReportDto> getMonthlyAttendanceReport(LocalDate monthStartDate, Long departmentId);
}