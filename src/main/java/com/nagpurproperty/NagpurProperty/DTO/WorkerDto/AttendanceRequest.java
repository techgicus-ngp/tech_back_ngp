package com.nagpurproperty.NagpurProperty.DTO.WorkerDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.AttendanceType;

import java.time.LocalDate;

public class AttendanceRequest {
    private Long workerId;
    private LocalDate date ;
    private String siteName;
    private AttendanceType attendanceType;


    public Long getWorkerId() {
        return workerId;
    }

    public void setWorkerId(Long workerId) {
        this.workerId = workerId;
    }

    public String getSiteName() {
        return siteName;
    }

    public void setSiteName(String siteName) {
        this.siteName = siteName;
    }

    public AttendanceType getAttendanceType() {
        return attendanceType;
    }

    public void setAttendanceType(AttendanceType attendanceType) {
        this.attendanceType = attendanceType;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}
