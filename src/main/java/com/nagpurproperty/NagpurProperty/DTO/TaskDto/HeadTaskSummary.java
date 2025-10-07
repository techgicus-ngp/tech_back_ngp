package com.nagpurproperty.NagpurProperty.DTO.TaskDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeStatus;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeZone;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.Gender;

public class HeadTaskSummary {
     private Long headId;
     private String name;
    private String emailId;
    private Gender gender;
    private String phoneNumber;
    private EmployeeStatus employeeStatus;
   private  EmployeeZone employeeZone;
    private Long assignedTaskCount;
    private Long completedTaskCount;
    private Long pendingTaskCount;
    private Long progressTaskCount;
    private Long reassignedTaskCount;

    public HeadTaskSummary(Long headId, String name, String emailId, Gender gender, String phoneNumber, EmployeeStatus employeeStatus, EmployeeZone employeeZone, Long assignedTaskCount, Long completedTaskCount, Long pendingTaskCount, Long progressTaskCount, Long reassignedTaskCount) {
        this.headId = headId;
        this.name = name;
        this.emailId = emailId;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
        this.employeeStatus = employeeStatus;
        this.employeeZone = employeeZone;
        this.assignedTaskCount = assignedTaskCount;
        this.completedTaskCount = completedTaskCount;
        this.pendingTaskCount = pendingTaskCount;
        this.progressTaskCount = progressTaskCount;
        this.reassignedTaskCount = reassignedTaskCount;
    }

    public Long getHeadId() {
        return headId;
    }

    public void setHeadId(Long headId) {
        this.headId = headId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public EmployeeStatus getEmployeeStatus() {
        return employeeStatus;
    }

    public void setEmployeeStatus(EmployeeStatus employeeStatus) {
        this.employeeStatus = employeeStatus;
    }

    public EmployeeZone getEmployeeZone() {
        return employeeZone;
    }

    public void setEmployeeZone(EmployeeZone employeeZone) {
        this.employeeZone = employeeZone;
    }

    public Long getAssignedTaskCount() {
        return assignedTaskCount;
    }

    public void setAssignedTaskCount(Long assignedTaskCount) {
        this.assignedTaskCount = assignedTaskCount;
    }

    public Long getCompletedTaskCount() {
        return completedTaskCount;
    }

    public void setCompletedTaskCount(Long completedTaskCount) {
        this.completedTaskCount = completedTaskCount;
    }

    public Long getPendingTaskCount() {
        return pendingTaskCount;
    }

    public void setPendingTaskCount(Long pendingTaskCount) {
        this.pendingTaskCount = pendingTaskCount;
    }

    public Long getProgressTaskCount() {
        return progressTaskCount;
    }

    public void setProgressTaskCount(Long progressTaskCount) {
        this.progressTaskCount = progressTaskCount;
    }

    public Long getReassignedTaskCount() {
        return reassignedTaskCount;
    }

    public void setReassignedTaskCount(Long reassignedTaskCount) {
        this.reassignedTaskCount = reassignedTaskCount;
    }
}
