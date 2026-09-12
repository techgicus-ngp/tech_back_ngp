package com.nagpurproperty.NagpurProperty.DTO.TaskDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskStatus;

import java.time.LocalDate;

public class UpdateTaskAssign {
    private TaskStatus taskStatus;
    private String delayReason;
    private String completedDate;


    public UpdateTaskAssign() {
    }

    public UpdateTaskAssign(TaskStatus taskStatus, String delayReason, String completedDate) {
        this.taskStatus = taskStatus;
        this.delayReason = delayReason;
        this.completedDate = completedDate;
    }

    public TaskStatus getTaskStatus() {
        return taskStatus;
    }

    public void setTaskStatus(TaskStatus taskStatus) {
        this.taskStatus = taskStatus;
    }

    public String getDelayReason() {
        return delayReason;
    }

    public void setDelayReason(String delayReason) {
        this.delayReason = delayReason;
    }

    public String getCompletedDate() {
        return completedDate;
    }

    public void setCompletedDate(String completedDate) {
        this.completedDate = completedDate;
    }
}