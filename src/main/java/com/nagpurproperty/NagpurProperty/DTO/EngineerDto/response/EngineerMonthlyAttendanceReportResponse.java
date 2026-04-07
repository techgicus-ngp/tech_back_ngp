package com.nagpurproperty.NagpurProperty.DTO.EngineerDto.response;


import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.DailyAttendanceDto;

import java.util.List;

public class EngineerMonthlyAttendanceReportResponse {

    private Long engineerId;
    private String engineerName;
    private String designation;
    private String month;                      // e.g. "JANUARY 2026"
    private Integer attendanceMarkedDays;      // total days attendance was marked
    private int presentDay;                    // PRESENT days count
    private int halfDay;                       // HALF_DAY count
    private int leaves;                        // ABSENT days count
    private List<DailyAttendanceDto> attendance; // full 30/31 day calendar

    public Long getEngineerId() { return engineerId; }
    public void setEngineerId(Long engineerId) { this.engineerId = engineerId; }

    public String getEngineerName() { return engineerName; }
    public void setEngineerName(String engineerName) { this.engineerName = engineerName; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public String getMonth() { return month; }
    public void setMonth(String month) { this.month = month; }

    public Integer getAttendanceMarkedDays() { return attendanceMarkedDays; }
    public void setAttendanceMarkedDays(Integer attendanceMarkedDays) {
        this.attendanceMarkedDays = attendanceMarkedDays;
    }

    public int getPresentDay() { return presentDay; }
    public void setPresentDay(int presentDay) { this.presentDay = presentDay; }

    public int getHalfDay() { return halfDay; }
    public void setHalfDay(int halfDay) { this.halfDay = halfDay; }

    public int getLeaves() { return leaves; }
    public void setLeaves(int leaves) { this.leaves = leaves; }

    public List<DailyAttendanceDto> getAttendance() { return attendance; }
    public void setAttendance(List<DailyAttendanceDto> attendance) {
        this.attendance = attendance;
    }
}