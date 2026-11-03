package com.nagpurproperty.NagpurProperty.DTO.EnginnerAttendanceDto;

import com.nagpurproperty.NagpurProperty.Entity.EngineerAttendance;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
public class EngineerDateWiseAttendanceResponse {
    private Long engineerId;
    private String engineerName;
    private String engineerPhoneNo;
    private EngineerAttendance.EngineerAttendanceStatus attendanceStatus;
    private LocalDateTime checkInTime;
    private LocalDateTime checkOutTime;
    private String workedHours;
    private EngineerAttendance.LocationStatus locationStatus;
    private String bikeReadingCheckInPhoto;
    private String bikeReadingCheckOutPhoto;
    private String note;
}
