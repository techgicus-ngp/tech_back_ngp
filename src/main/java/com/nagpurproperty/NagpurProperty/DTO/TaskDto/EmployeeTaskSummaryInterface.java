package com.nagpurproperty.NagpurProperty.DTO.TaskDto;

public interface EmployeeTaskSummaryInterface {
    Long getEmployeeId();
    String getEmailId();
    String getEmployeeName();
    String getEmployeeZone();
    String getEmployeeStatus();
    Long getAssignedTaskCount();
    Long  getCompletedTaskCount();
    Long getPendingTaskCount();
    Long getProgressTaskCount();
    Long getReassignedTaskCount();
}
