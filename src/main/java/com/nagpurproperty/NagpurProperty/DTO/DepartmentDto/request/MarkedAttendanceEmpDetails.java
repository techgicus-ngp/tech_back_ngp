package com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.request;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.AttendanceStatus;

public class MarkedAttendanceEmpDetails {
    private Long employeeId;
    private AttendanceStatus attendanceStatus;
    public MarkedAttendanceEmpDetails(){}
    public MarkedAttendanceEmpDetails(Long employeeId, AttendanceStatus attendanceStatus) {
        this.employeeId = employeeId;
        this.attendanceStatus = attendanceStatus;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public AttendanceStatus getAttendanceStatus() {
        return attendanceStatus;
    }

    public void setAttendanceStatus(AttendanceStatus attendanceStatus) {
        this.attendanceStatus = attendanceStatus;
    }
}