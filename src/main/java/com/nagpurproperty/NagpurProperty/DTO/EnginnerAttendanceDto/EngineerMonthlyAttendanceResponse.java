package com.nagpurproperty.NagpurProperty.DTO.EnginnerAttendanceDto;


import lombok.Builder;
import lombok.Data;

import java.util.List;

// EngineerMonthlyAttendanceResponse.java
@Data
@Builder
public class EngineerMonthlyAttendanceResponse {
    private Long engineerId;
    private String engineerName;
    private String engineerPhoneNo;
    private String month;
    private int year;

    // Summary counts
    private long totalPresent;
    private long totalLate;
    private long totalHalfDay;
    private long totalAbsent;
    private String totalWorkedHours;

    // Day by day records
    private List<EngineerDailyAttendanceResponse> attendanceRecords;

    private String message;
    private String note;
}
