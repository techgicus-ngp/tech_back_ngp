package com.nagpurproperty.NagpurProperty.DTO.EnginnerAttendanceDto;

import com.nagpurproperty.NagpurProperty.Entity.EngineerAttendance;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

// EngineerDailyAttendanceResponse.java
@Data
@Builder
public class EngineerDailyAttendanceResponse {
    private Long attendanceId;
    private LocalDate attendanceDate;
    private EngineerAttendance.EngineerAttendanceStatus attendanceStatus;
    private LocalDateTime checkInTime;
    private LocalDateTime checkOutTime;
    private String workedHours;
    private EngineerAttendance.LocationStatus locationStatus;
    private String note;
}
