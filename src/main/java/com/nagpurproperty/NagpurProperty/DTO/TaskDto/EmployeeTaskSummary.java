package com.nagpurproperty.NagpurProperty.DTO.TaskDto;

public class EmployeeTaskSummary {
     private Long employeeId;
     private String emailId;
     private String employeeName;
     private String employeeZone;
     private String employeeStatus;
     private Long assignedTaskCount;
     private Long completedTaskCount;
     private Long pendingTaskCount;
     private Long progressTaskCount;
     private Long reassignedTaskCount;

    public EmployeeTaskSummary() {
    }

    public EmployeeTaskSummary(Long employeeId, String emailId, String employeeName, String employeeZone, String employeeStatus, Long assignedTaskCount, Long completedTaskCount, Long pendingTaskCount, Long progressTaskCount, Long reassignedTaskCount) {
        this.employeeId = employeeId;
        this.emailId = emailId;
        this.employeeName = employeeName;
        this.employeeZone = employeeZone;
        this.employeeStatus = employeeStatus;
        this.assignedTaskCount = assignedTaskCount;
        this.completedTaskCount = completedTaskCount;
        this.pendingTaskCount = pendingTaskCount;
        this.progressTaskCount = progressTaskCount;
        this.reassignedTaskCount = reassignedTaskCount;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getEmployeeStatus() {
        return employeeStatus;
    }

    public void setEmployeeStatus(String employeeStatus) {
        this.employeeStatus = employeeStatus;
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

    public String getEmployeeZone() {
        return employeeZone;
    }

    public void setEmployeeZone(String employeeZone) {
        this.employeeZone = employeeZone;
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
