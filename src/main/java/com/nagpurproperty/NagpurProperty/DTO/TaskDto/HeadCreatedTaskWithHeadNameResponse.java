package com.nagpurproperty.NagpurProperty.DTO.TaskDto;

import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.DepartmentResponse;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskPriority;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZonedDateTime;

public class HeadCreatedTaskWithHeadNameResponse {

    private Long taskId;
    private String taskName;
    private String taskDescription;
    private TaskPriority priority;
    private LocalDate dueDate;
    private LocalTime dueTime;
    // private TaskStatus taskStatus;
    // private String delayReason;
    // private LocalDate assignedDate;
    // private LocalDate completedDate;
    private String headName;
    private ZonedDateTime taskCreatedAt;

    public HeadCreatedTaskWithHeadNameResponse() {
    }

//    public HeadCreatedTaskWithHeadNameResponse(Long taskId, String taskName, String taskDescription, TaskPriority priority, LocalDate dueDate, TaskStatus taskStatus, String delayReason, LocalDate assignedDate, LocalDate completedDate, String headName) {
//        this.taskId = taskId;
//        this.taskName = taskName;
//        this.taskDescription = taskDescription;
//        this.priority = priority;
//        this.dueDate = dueDate;
//        this.taskStatus = taskStatus;
//        this.delayReason = delayReason;
//        this.assignedDate = assignedDate;
//        this.completedDate = completedDate;
//        this.headName = headName;
//    }


    public HeadCreatedTaskWithHeadNameResponse(Long taskId, String taskName, String taskDescription, TaskPriority priority, LocalDate dueDate, LocalTime dueTime, String headName, ZonedDateTime taskCreatedAt) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.taskDescription = taskDescription;
        this.priority = priority;
        this.dueDate = dueDate;
        this.dueTime = dueTime;
        this.headName = headName;
        this.taskCreatedAt = taskCreatedAt;
    }

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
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


    public String getHeadName() {
        return headName;
    }

    public void setHeadName(String headName) {
        this.headName = headName;
    }

    public ZonedDateTime getTaskCreatedAt() {
        return taskCreatedAt;
    }

    public void setTaskCreatedAt(ZonedDateTime taskCreatedAt) {
        this.taskCreatedAt = taskCreatedAt;
    }

    public LocalTime getDueTime() {
        return dueTime;
    }

    public void setDueTime(LocalTime dueTime) {
        this.dueTime = dueTime;
    }
}