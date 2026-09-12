package com.nagpurproperty.NagpurProperty.DTO.TaskDto;

import java.time.LocalDate;

public class TaskAssignmentHistory {
    private String userName;
    private String emailId;
    private LocalDate assigneeDate;

    public TaskAssignmentHistory() {
    }

    public TaskAssignmentHistory(String userName, String emailId, LocalDate assigneeDate) {
        this.userName = userName;
        this.emailId = emailId;
        this.assigneeDate = assigneeDate;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public LocalDate getAssigneeDate() {
        return assigneeDate;
    }

    public void setAssigneeDate(LocalDate assigneeDate) {
        this.assigneeDate = assigneeDate;
    }
}