package com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response;

import java.util.List;

public class MonthlyAttendanceReportDto {
    private Long employeeId;
    private String employeeName;
    private String designation;
    private String month;
    private Integer attendanceMarkedDay;
    private int presentDay;
    private int leaves;
    private List<DailyAttendanceDto> attendance;

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public Integer getAttendanceMarkedDay() {
        return attendanceMarkedDay;
    }

    public void setAttendanceMarkedDay(Integer attendanceMarkedDay) {
        this.attendanceMarkedDay = attendanceMarkedDay;
    }

    public int getPresentDay() {
        return presentDay;
    }

    public void setPresentDay(int presentDay) {
        this.presentDay = presentDay;
    }

    public int getLeaves() {
        return leaves;
    }

    public void setLeaves(int leaves) {
        this.leaves = leaves;
    }

    public List<DailyAttendanceDto> getAttendance() {
        return attendance;
    }

    public void setAttendance(List<DailyAttendanceDto> attendance) {
        this.attendance = attendance;
    }
}