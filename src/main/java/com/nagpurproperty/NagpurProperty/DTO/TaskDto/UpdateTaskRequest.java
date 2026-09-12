package com.nagpurproperty.NagpurProperty.DTO.TaskDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskPriority;

import java.time.LocalDate;
import java.time.LocalTime;

public class UpdateTaskRequest {
    private String taskName;
    private String taskDescription;
    private TaskPriority priority;
    private LocalDate dueDate;
    private LocalTime dueTime;

    public UpdateTaskRequest() {
    }

    public UpdateTaskRequest(String taskName, String taskDescription, TaskPriority priority, LocalDate dueDate, LocalTime dueTime) {
        this.taskName = taskName;
        this.taskDescription = taskDescription;
        this.priority = priority;
        this.dueDate = dueDate;
        this.dueTime = dueTime;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public String getTaskDescription() {
        return taskDescription;
    }

    public void setTaskDescription(String taskDescription) {
        this.taskDescription = taskDescription;
    }

    public TaskPriority getPriority() {
        return priority;
    }

    public void setPriority(TaskPriority priority) {
        this.priority = priority;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalTime getDueTime() {
        return dueTime;
    }

    public void setDueTime(LocalTime dueTime) {
        this.dueTime = dueTime;
    }
}