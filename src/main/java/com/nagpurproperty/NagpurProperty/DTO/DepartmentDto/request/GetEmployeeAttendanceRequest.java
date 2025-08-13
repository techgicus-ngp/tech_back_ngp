package com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.request;

public class GetEmployeeAttendanceRequest {
    private String attendanceDate;
    private Long departmentId;
    public GetEmployeeAttendanceRequest(){}
    public GetEmployeeAttendanceRequest(String attendanceDate, Long departmentId) {
        this.attendanceDate = attendanceDate;
        this.departmentId = departmentId;
    }

    public String getAttendanceDate() {
        return attendanceDate;
    }

    public void setAttendanceDate(String attendanceDate) {
        this.attendanceDate = attendanceDate;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }
}