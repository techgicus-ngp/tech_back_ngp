package com.nagpurproperty.NagpurProperty.Entity;


import com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskCreatorType;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskPriority;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long taskId;

    private String taskName;

    private String taskDescription;

    @Enumerated(EnumType.STRING)
    private TaskPriority taskPriority;

    private LocalDate dueDate;

    private LocalTime dueTime;

    private Long creatorId;

     @Enumerated(EnumType.STRING)
     @Column(length = 100)
     private TaskCreatorType taskCreatorType;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;


    @OneToMany(mappedBy = "task",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<TaskAssignment> assignments = new ArrayList<>();

    private ZonedDateTime createdAt;

    public Task() {
    }

    public Task(Long taskId, String taskName, String taskDescription, TaskPriority taskPriority, LocalDate dueDate, LocalTime dueTime, Long creatorId, TaskCreatorType taskCreatorType, Department department, List<TaskAssignment> assignments, ZonedDateTime createdAt) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.taskDescription = taskDescription;
        this.taskPriority = taskPriority;
        this.dueDate = dueDate;
        this.dueTime = dueTime;
        this.creatorId = creatorId;
        this.taskCreatorType = taskCreatorType;
        this.department = department;
        this.assignments = assignments;
        this.createdAt = createdAt;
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

    public TaskPriority getTaskPriority() {
        return taskPriority;
    }

    public void setTaskPriority(TaskPriority taskPriority) {
        this.taskPriority = taskPriority;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public List<TaskAssignment> getAssignments() {
        return assignments;
    }

    public void setAssignments(List<TaskAssignment> assignments) {
        this.assignments = assignments;
    }

    public Long getCreatorId() {
        return creatorId;
    }

    public void setCreatorId(Long creatorId) {
        this.creatorId = creatorId;
    }

    public TaskCreatorType getTaskCreatorType() {
        return taskCreatorType;
    }

    public void setTaskCreatorType(TaskCreatorType taskCreatorType) {
        this.taskCreatorType = taskCreatorType;
    }

    public ZonedDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(ZonedDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalTime getDueTime() {
        return dueTime;
    }

    public void setDueTime(LocalTime dueTime) {
        this.dueTime = dueTime;
    }
}