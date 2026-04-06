package com.nagpurproperty.NagpurProperty.DTO.EngineerDto.response;



public class EngineerMonthlyAttendanceReportResponse {

    private Long engineerId;
    private String engineerName;
    private String designation;
    private int totalPresent;
    private int totalAbsent;
    private int totalHalfDay;
    private int totalWorkingDays;

    public Long getEngineerId() { return engineerId; }
    public void setEngineerId(Long engineerId) { this.engineerId = engineerId; }


    public String getEngineerName() { return engineerName; }
    public void setEngineerName(String engineerName) { this.engineerName = engineerName; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public int getTotalPresent() { return totalPresent; }
    public void setTotalPresent(int totalPresent) { this.totalPresent = totalPresent; }

    public int getTotalAbsent() { return totalAbsent; }
    public void setTotalAbsent(int totalAbsent) { this.totalAbsent = totalAbsent; }

    public int getTotalHalfDay() { return totalHalfDay; }
    public void setTotalHalfDay(int totalHalfDay) { this.totalHalfDay = totalHalfDay; }

    public int getTotalWorkingDays() { return totalWorkingDays; }
    public void setTotalWorkingDays(int totalWorkingDays) { this.totalWorkingDays = totalWorkingDays; }
}
