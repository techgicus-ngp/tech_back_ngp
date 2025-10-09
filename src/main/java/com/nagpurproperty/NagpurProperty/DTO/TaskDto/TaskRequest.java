package com.nagpurproperty.NagpurProperty.DTO.TaskDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskPriority;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class TaskRequest {

    private String taskName;
    private String taskDescription;
    private TaskPriority priority;
    private LocalDate dueDate;
    private LocalTime dueTime;
    private Long departmentId;

    private List<AssigneeInfo> assignees;

    public TaskRequest() {
    }

    public TaskRequest(String taskName, String taskDescription, TaskPriority priority, LocalDate dueDate, LocalTime dueTime, Long departmentId, List<AssigneeInfo> assignees) {
        this.taskName = taskName;
        this.taskDescription = taskDescription;
        this.priority = priority;
        this.dueDate = dueDate;
        this.dueTime = dueTime;
        this.departmentId = departmentId;
        this.assignees = assignees;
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

    public Long getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }

    public List<AssigneeInfo> getAssignees() {
        return assignees;
    }

    public void setAssignees(List<AssigneeInfo> assignees) {
        this.assignees = assignees;
    }

    public LocalTime getDueTime() {
        return dueTime;
    }

    public void setDueTime(LocalTime dueTime) {
        this.dueTime = dueTime;
    }
}