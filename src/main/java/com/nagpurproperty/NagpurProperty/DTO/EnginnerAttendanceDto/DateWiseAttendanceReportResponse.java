package com.nagpurproperty.NagpurProperty.DTO.EnginnerAttendanceDto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;


@Data
@Builder
public class DateWiseAttendanceReportResponse {
    private LocalDate attendanceDate;

    private int totalEngineers;

    private long totalPresent;
    private long totalLate;
    private long totalHalfDay;
    private long totalAbsent;

    private List<EngineerDateWiseAttendanceResponse> attendanceRecords;

   // private String message;
}
