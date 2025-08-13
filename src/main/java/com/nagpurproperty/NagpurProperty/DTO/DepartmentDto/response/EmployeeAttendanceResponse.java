package com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.AttendanceStatus;

public class EmployeeAttendanceResponse {

    private Long employeeId;
    private String employeeCode;
    private String employeeName;
    private String phoneNumber;
    private String designation;
    private AttendanceStatus attendanceStatus;
    public EmployeeAttendanceResponse(){}
    public EmployeeAttendanceResponse(Long employeeId, String employeeCode, String employeeName, String phoneNumber, String designation, AttendanceStatus attendanceStatus) {
        this.employeeId = employeeId;
        this.employeeCode = employeeCode;
        this.employeeName = employeeName;
        this.phoneNumber = phoneNumber;
        this.designation = designation;
        this.attendanceStatus = attendanceStatus;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeCode() {
        return employeeCode;
    }

    public void setEmployeeCode(String employeeCode) {
        this.employeeCode = employeeCode;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public AttendanceStatus getAttendanceStatus() {
        return attendanceStatus;
    }

    public void setAttendanceStatus(AttendanceStatus attendanceStatus) {
        this.attendanceStatus = attendanceStatus;
    }
}