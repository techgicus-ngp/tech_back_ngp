package com.nagpurproperty.NagpurProperty.Entity;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.time.ZonedDateTime;


@Entity
public class TaskAssignmentDelayHistory {

      @Id
      @GeneratedValue(strategy = GenerationType.IDENTITY)
      private Long taskAssignmentDelayHistoryId;

      @ManyToOne
      @JoinColumn(name = "task_assignment_id",nullable = false)
      private TaskAssignment taskAssignment;

      @Enumerated(EnumType.STRING)
      private TaskStatus taskStatus;

      private String delayReason;

      private ZonedDateTime createdAt;

    public TaskAssignmentDelayHistory() {
    }

    public TaskAssignmentDelayHistory(Long taskAssignmentDelayHistoryId, TaskAssignment taskAssignment, TaskStatus taskStatus, String delayReason, ZonedDateTime createdAt) {
        this.taskAssignmentDelayHistoryId = taskAssignmentDelayHistoryId;
        this.taskAssignment = taskAssignment;
        this.taskStatus = taskStatus;
        this.delayReason = delayReason;
        this.createdAt = createdAt;
    }

    public Long getTaskAssignmentDelayHistoryId() {
        return taskAssignmentDelayHistoryId;
    }

    public void setTaskAssignmentDelayHistoryId(Long taskAssignmentDelayHistoryId) {
        this.taskAssignmentDelayHistoryId = taskAssignmentDelayHistoryId;
    }

    public TaskAssignment getTaskAssignment() {
        return taskAssignment;
    }

    public void setTaskAssignment(TaskAssignment taskAssignment) {
        this.taskAssignment = taskAssignment;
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

    public ZonedDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(ZonedDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
