package com.nagpurproperty.NagpurProperty.DTO.EngineerDto.request;


import com.nagpurproperty.NagpurProperty.Entity.enumeration.AttendanceStatus;

public class MarkedEngineerAttendanceDetail {

    private Long engineerId;
    private AttendanceStatus attendanceStatus;

    public Long getEngineerId() { return engineerId; }
    public void setEngineerId(Long engineerId) { this.engineerId = engineerId; }

    public AttendanceStatus getAttendanceStatus() { return attendanceStatus; }
    public void setAttendanceStatus(AttendanceStatus attendanceStatus) { this.attendanceStatus = attendanceStatus; }
}