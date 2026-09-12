package com.nagpurproperty.NagpurProperty.DTO.EngineerDto.request;


import java.time.LocalDate;
import java.util.List;

public class MarkedEngineerAttendanceRequest {

    private LocalDate attendanceDate;
    private List<MarkedEngineerAttendanceDetail> attendanceDetails;

    public LocalDate getAttendanceDate() { return attendanceDate; }
    public void setAttendanceDate(LocalDate attendanceDate) { this.attendanceDate = attendanceDate; }

    public List<MarkedEngineerAttendanceDetail> getAttendanceDetails() { return attendanceDetails; }
    public void setAttendanceDetails(List<MarkedEngineerAttendanceDetail> attendanceDetails) {
        this.attendanceDetails = attendanceDetails;
    }
}
