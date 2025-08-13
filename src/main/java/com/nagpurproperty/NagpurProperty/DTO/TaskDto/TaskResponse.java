package com.nagpurproperty.NagpurProperty.DTO.TaskDto;

import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.DepartmentResponse;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskPriority;

import java.time.LocalDate;
import java.util.List;

public class TaskResponse {

    private Long taskId;
    private String taskName;
    private String taskDescription;
    private TaskPriority priority;
    private LocalDate dueDate;
    private DepartmentResponse department;

  //  private List<AssigneeInfo> assigneeInfo;

    public TaskResponse() {
    }

    public TaskResponse(Long taskId, String taskName, String taskDescription, TaskPriority priority, LocalDate dueDate, DepartmentResponse department) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.taskDescription = taskDescription;
        this.priority = priority;
        this.dueDate = dueDate;
        this.department = department;
    }

    //    public TaskResponse(Long taskId, String taskName, String taskDescription, TaskPriority priority, LocalDate dueDate, DepartmentResponse department, List<AssigneeInfo> assigneeInfo) {
//        this.taskId = taskId;
//        this.taskName = taskName;
//        this.taskDescription = taskDescription;
//        this.priority = priority;
//        this.dueDate = dueDate;
//        this.department = department;
//        this.assigneeInfo = assigneeInfo;
//    }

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

    public DepartmentResponse getDepartment() {
        return department;
    }

    public void setDepartment(DepartmentResponse department) {
        this.department = department;
    }

//    public List<AssigneeInfo> getAssigneeInfo() {
//        return assigneeInfo;
//    }
//
//    public void setAssigneeInfo(List<AssigneeInfo> assigneeInfo) {
//        this.assigneeInfo = assigneeInfo;
//    }
}