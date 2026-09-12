package com.nagpurproperty.NagpurProperty.DTO.TaskDto;

import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.DepartmentResponse;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskPriority;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskStatus;

import java.time.LocalDate;
import java.time.LocalTime;

public class TaskAssignInfoResponse {
    private Long taskId;
    private String taskName;
    private String taskDescription;
    private TaskPriority priority;
    private LocalDate dueDate;
    private LocalTime dueTime;
    private Long taskAssignmentId;
    private TaskStatus taskStatus;
  //  private String delayReason;
    private LocalDate assignedDate;
    private LocalDate completedDate;

    public TaskAssignInfoResponse() {
    }

//    public TaskAssignInfoResponse(Long taskId, String taskName, String taskDescription, TaskPriority priority, LocalDate dueDate, LocalTime dueTime, Long taskAssignmentId, TaskStatus taskStatus, String delayReason, LocalDate assignedDate, LocalDate completedDate) {
//        this.taskId = taskId;
//        this.taskName = taskName;
//        this.taskDescription = taskDescription;
//        this.priority = priority;
//        this.dueDate = dueDate;
//        this.dueTime = dueTime;
//        this.taskAssignmentId = taskAssignmentId;
//        this.taskStatus = taskStatus;
//        this.delayReason = delayReason;
//        this.assignedDate = assignedDate;
//        this.completedDate = completedDate;
//    }


    public TaskAssignInfoResponse(Long taskId, String taskName, String taskDescription, TaskPriority priority, LocalDate dueDate, LocalTime dueTime, Long taskAssignmentId, TaskStatus taskStatus, LocalDate assignedDate, LocalDate completedDate) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.taskDescription = taskDescription;
        this.priority = priority;
        this.dueDate = dueDate;
        this.dueTime = dueTime;
        this.taskAssignmentId = taskAssignmentId;
        this.taskStatus = taskStatus;
        this.assignedDate = assignedDate;
        this.completedDate = completedDate;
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

    public TaskStatus getTaskStatus() {
        return taskStatus;
    }

    public void setTaskStatus(TaskStatus taskStatus) {
        this.taskStatus = taskStatus;
    }

//    public String getDelayReason() {
//        return delayReason;
//    }
//
//    public void setDelayReason(String delayReason) {
//        this.delayReason = delayReason;
//    }

    public LocalDate getAssignedDate() {
        return assignedDate;
    }

    public void setAssignedDate(LocalDate assignedDate) {
        this.assignedDate = assignedDate;
    }

    public LocalDate getCompletedDate() {
        return completedDate;
    }

    public void setCompletedDate(LocalDate completedDate) {
        this.completedDate = completedDate;
    }

    public Long getTaskAssignmentId() {
        return taskAssignmentId;
    }

    public void setTaskAssignmentId(Long taskAssignmentId) {
        this.taskAssignmentId = taskAssignmentId;
    }

    public LocalTime getDueTime() {
        return dueTime;
    }

    public void setDueTime(LocalTime dueTime) {
        this.dueTime = dueTime;
    }
}