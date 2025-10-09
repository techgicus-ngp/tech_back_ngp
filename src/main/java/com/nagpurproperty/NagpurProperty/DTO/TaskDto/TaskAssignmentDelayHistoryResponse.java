package com.nagpurproperty.NagpurProperty.DTO.TaskDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskStatus;

import java.time.LocalDate;
import java.time.LocalTime;

public class TaskAssignmentDelayHistoryResponse {

    private LocalDate date;
    private LocalTime time;
    private String delayReason;
    private TaskStatus taskStatus;

    public TaskAssignmentDelayHistoryResponse() {
    }

    public TaskAssignmentDelayHistoryResponse(LocalDate date, LocalTime time, String delayReason, TaskStatus taskStatus) {
        this.date = date;
        this.time = time;
        this.delayReason = delayReason;
        this.taskStatus = taskStatus;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public String getDelayReason() {
        return delayReason;
    }

    public void setDelayReason(String delayReason) {
        this.delayReason = delayReason;
    }

    public TaskStatus getTaskStatus() {
        return taskStatus;
    }

    public void setTaskStatus(TaskStatus taskStatus) {
        this.taskStatus = taskStatus;
    }
}
