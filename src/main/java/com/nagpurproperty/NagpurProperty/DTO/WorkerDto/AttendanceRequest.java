package com.nagpurproperty.NagpurProperty.DTO.WorkerDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.AttendanceType;

import java.time.LocalDate;

public class AttendanceRequest {
    private Long workerId;
    private LocalDate date ;
//    private boolean present;
    private AttendanceType attendanceType;


    public Long getWorkerId() {
        return workerId;
    }

    public void setWorkerId(Long workerId) {
        this.workerId = workerId;
    }

//    public boolean isPresent() {
//        return present;
//    }
//
//    public void setPresent(boolean present) {
//        this.present = present;
//    }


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
