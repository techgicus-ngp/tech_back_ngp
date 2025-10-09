package com.nagpurproperty.NagpurProperty.Entity;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.AssigneeType;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskStatus;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;


@Entity
public class TaskAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long taskAssignmentId;

    @ManyToOne
    @JoinColumn(name = "task_id")
    private Task task;

    private Long assignedId;

    @Enumerated(EnumType.STRING)
    private AssigneeType assigneeType;


    @Enumerated(EnumType.STRING)
    private TaskStatus status = TaskStatus.PENDING;

//    private String delayReason;
    private LocalDate assignedDate;
    private LocalDate completedDate;
    private Long replacedTaskAssignmentId;

    @OneToMany(mappedBy = "taskAssignment",cascade = CascadeType.ALL,orphanRemoval = true)
    private Set<TaskAssignmentDelayHistory> taskAssignmentDelayHistories = new HashSet<>();

    public TaskAssignment() {
    }

//    public TaskAssignment(Long taskAssignmentId, Task task, Long assignedId, AssigneeType assigneeType, TaskStatus status, String delayReason, LocalDate assignedDate, LocalDate completedDate, Long replacedTaskAssignmentId) {
//        this.taskAssignmentId = taskAssignmentId;
//        this.task = task;
//        this.assignedId = assignedId;
//        this.assigneeType = assigneeType;
//        this.status = status;
//        this.delayReason = delayReason;
//        this.assignedDate = assignedDate;
//        this.completedDate = completedDate;
//        this.replacedTaskAssignmentId = replacedTaskAssignmentId;
//    }


//    public TaskAssignment(Long taskAssignmentId, Task task, Long assignedId, AssigneeType assigneeType, TaskStatus status, LocalDate assignedDate, LocalDate completedDate, Long replacedTaskAssignmentId) {
//        this.taskAssignmentId = taskAssignmentId;
//        this.task = task;
//        this.assignedId = assignedId;
//        this.assigneeType = assigneeType;
//        this.status = status;
//        this.assignedDate = assignedDate;
//        this.completedDate = completedDate;
//        this.replacedTaskAssignmentId = replacedTaskAssignmentId;
//    }


    public TaskAssignment(Long taskAssignmentId, Task task, Long assignedId, AssigneeType assigneeType, TaskStatus status, LocalDate assignedDate, LocalDate completedDate, Long replacedTaskAssignmentId, Set<TaskAssignmentDelayHistory> taskAssignmentDelayHistories) {
        this.taskAssignmentId = taskAssignmentId;
        this.task = task;
        this.assignedId = assignedId;
        this.assigneeType = assigneeType;
        this.status = status;
        this.assignedDate = assignedDate;
        this.completedDate = completedDate;
        this.replacedTaskAssignmentId = replacedTaskAssignmentId;
        this.taskAssignmentDelayHistories = taskAssignmentDelayHistories;
    }

    public Long getTaskAssignmentId() {
        return taskAssignmentId;
    }

    public void setTaskAssignmentId(Long taskAssignmentId) {
        this.taskAssignmentId = taskAssignmentId;
    }

    public Task getTask() {
        return task;
    }

    public void setTask(Task task) {
        this.task = task;
    }

    public Long getAssignedId() {
        return assignedId;
    }

    public void setAssignedId(Long assignedId) {
        this.assignedId = assignedId;
    }

    public AssigneeType getAssigneeType() {
        return assigneeType;
    }

    public void setAssigneeType(AssigneeType assigneeType) {
        this.assigneeType = assigneeType;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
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

    public Long getReplacedTaskAssignmentId() {
        return replacedTaskAssignmentId;
    }

    public void setReplacedTaskAssignmentId(Long replacedTaskAssignmentId) {
        this.replacedTaskAssignmentId = replacedTaskAssignmentId;
    }

    public Set<TaskAssignmentDelayHistory> getTaskAssignmentDelayHistories() {
        return taskAssignmentDelayHistories;
    }

    public void setTaskAssignmentDelayHistories(Set<TaskAssignmentDelayHistory> taskAssignmentDelayHistories) {
        this.taskAssignmentDelayHistories = taskAssignmentDelayHistories;
    }
}