package com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response;

import java.time.LocalDate;

public class DailyAttendanceDto {
    private LocalDate date;
    private String day;
    private String attendanceStatus;
    private String typeOfDay;

    public DailyAttendanceDto(LocalDate date, String day, String attendanceStatus, String typeOfDay) {
        this.date = date;
        this.day = day;
        this.attendanceStatus = attendanceStatus;
        this.typeOfDay = typeOfDay;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getDay() {
        return day;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public String getAttendanceStatus() {
        return attendanceStatus;
    }

    public void setAttendanceStatus(String attendanceStatus) {
        this.attendanceStatus = attendanceStatus;
    }

    public String getTypeOfDay() {
        return typeOfDay;
    }

    public void setTypeOfDay(String typeOfDay) {
        this.typeOfDay = typeOfDay;
    }
}