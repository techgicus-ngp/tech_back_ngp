package com.nagpurproperty.NagpurProperty.DTO.WorkerDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.AttendanceType;

import java.time.LocalDate;

public class AttendanceDTO {
    private LocalDate date;
    private AttendanceType attendanceType;

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public AttendanceType getAttendanceType() {
        return attendanceType;
    }

    public void setAttendanceType(AttendanceType attendanceType) {
        this.attendanceType = attendanceType;
    }
}