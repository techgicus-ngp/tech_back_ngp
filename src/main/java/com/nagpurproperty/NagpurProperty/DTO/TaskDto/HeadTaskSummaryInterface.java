package com.nagpurproperty.NagpurProperty.DTO.TaskDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeStatus;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeZone;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.Gender;

public interface HeadTaskSummaryInterface {
     Long getHeadId();
     String getName();
     String getEmailId();
    Gender getGender();
    String getPhoneNumber();
    EmployeeStatus getEmployeeStatus();
    EmployeeZone getEmployeeZone();
    Long getAssignedTaskCount();
    Long  getCompletedTaskCount();
    Long getPendingTaskCount();
    Long getProgressTaskCount();
    Long getReassignedTaskCount();
}
