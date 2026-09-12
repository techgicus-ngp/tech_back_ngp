package com.nagpurproperty.NagpurProperty.DTO.EngineerDto.response;



import com.nagpurproperty.NagpurProperty.Entity.enumeration.AttendanceStatus;

public class EngineerAttendanceResponse {

    private Long engineerId;
    private String engineerName;
    private String designation;
    private String phoneNumber;
    private AttendanceStatus attendanceStatus;

    public Long getEngineerId() { return engineerId; }
    public void setEngineerId(Long engineerId) { this.engineerId = engineerId; }


    public String getEngineerName() { return engineerName; }
    public void setEngineerName(String engineerName) { this.engineerName = engineerName; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public AttendanceStatus getAttendanceStatus() { return attendanceStatus; }
    public void setAttendanceStatus(AttendanceStatus attendanceStatus) { this.attendanceStatus = attendanceStatus; }
}