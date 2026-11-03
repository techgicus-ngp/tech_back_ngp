package com.nagpurproperty.NagpurProperty.DTO.EnginnerAttendanceDto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.nagpurproperty.NagpurProperty.Entity.EngineerAttendance.*;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class EngineerAttendanceResponse {

    private Long attendanceId;
    private Long engineerId;
    private String engineerName;
    private String engineerPhoneNo;
    private LocalDate attendanceDate;

    // check-in
    @JsonFormat(pattern = "dd-MM-yyyy HH:mm:ss")
    private LocalDateTime checkInTime;

    private EngineerAttendanceStatus attendanceStatus;
    private Double checkInLatitude;
    private Double checkInLongitude;
    private String checkInAddress;
    private LocationStatus locationStatus;

    // bike reading check-in
    private Double manualBikeReadingIn;
//    private Double ocrBikeReadingIn;
//    private Boolean bikeReadingMatchIn;
    private String bikeReadingPhotoPathIn;

    // check-out
    private LocalDateTime checkOutTime;
    private Double checkOutLatitude;
    private Double checkOutLongitude;
    private String checkOutAddress;

    // bike reading check-out
    private Double manualBikeReadingOut;
//    private Double ocrBikeReadingOut;
//    private Boolean bikeReadingMatchOut;
    private String bikeReadingPhotoPathOut;

    // summary
    private String workedTime;

    private String message;

    private String note;

}
