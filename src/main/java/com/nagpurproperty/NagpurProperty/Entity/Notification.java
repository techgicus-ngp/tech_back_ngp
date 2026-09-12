package com.nagpurproperty.NagpurProperty.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

@Entity
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long notificationId;

    private String title;

    private String body;

    private boolean isRead = false;

    private LocalDateTime sentAt;

    private Long ownerId;

    private String ownerType;

    private Long leadId;

    private Long leadLogId;

    private Long taskId;

    private Long machineId;

    public Notification() {
    }

    public Notification(Long notificationId, String title, String body, boolean isRead, LocalDateTime sentAt, Long ownerId, String ownerType, Long leadId, Long leadLogId, Long taskId) {
        this.notificationId = notificationId;
        this.title = title;
        this.body = body;
        this.isRead = isRead;
        this.sentAt = sentAt;
        this.ownerId = ownerId;
        this.ownerType = ownerType;
        this.leadId = leadId;
        this.leadLogId = leadLogId;
        this.taskId = taskId;
    }

    public Long getNotificationId() {
        return notificationId;
    }

    public void setNotificationId(Long notificationId) {
        this.notificationId = notificationId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public boolean isRead() {
        return isRead;
    }

    public void setRead(boolean read) {
        isRead = read;
    }

    public LocalDateTime getSentAt() {
        return sentAt;
    }

    public void setSentAt(LocalDateTime sentAt) {
        this.sentAt = sentAt;
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
    }

    public String getOwnerType() {
        return ownerType;
    }

    public void setOwnerType(String ownerType) {
        this.ownerType = ownerType;
    }

    public Long getLeadId() {
        return leadId;
    }

    public void setLeadId(Long leadId) {
        this.leadId = leadId;
    }

    public Long getLeadLogId() {
        return leadLogId;
    }

    public void setLeadLogId(Long leadLogId) {
        this.leadLogId = leadLogId;
    }

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public Long getMachineId() {
        return machineId;
    }

    public void setMachineId(Long machineId) {
        this.machineId = machineId;
    }
}