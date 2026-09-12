package com.nagpurproperty.NagpurProperty.Entity;


import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class PartnerNotification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long partnerNotificationId;

    private String title;

    private String body;

    private boolean isRead = false;

    private LocalDateTime sentAt;

    @ManyToOne(fetch = FetchType.LAZY)
    private Partner partner;


    public PartnerNotification() {
    }

    public PartnerNotification(Long partnerNotificationId, String title, String body, boolean isRead, LocalDateTime sentAt, Partner partner) {
        this.partnerNotificationId = partnerNotificationId;
        this.title = title;
        this.body = body;
        this.isRead = isRead;
        this.sentAt = sentAt;
        this.partner = partner;
    }

    public Long getPartnerNotificationId() {
        return partnerNotificationId;
    }

    public void setPartnerNotificationId(Long partnerNotificationId) {
        this.partnerNotificationId = partnerNotificationId;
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

    public Partner getPartner() {
        return partner;
    }

    public void setPartner(Partner partner) {
        this.partner = partner;
    }
}