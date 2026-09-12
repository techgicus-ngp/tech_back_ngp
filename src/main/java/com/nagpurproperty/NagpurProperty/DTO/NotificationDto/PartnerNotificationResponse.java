package com.nagpurproperty.NagpurProperty.DTO.NotificationDto;

public class PartnerNotificationResponse {
    private Long partnerNotificationId;

    private String title;

    private String body;

    private String sentAgo;


    public PartnerNotificationResponse() {
    }

    public PartnerNotificationResponse(Long partnerNotificationId, String title, String body, String sentAgo) {
        this.partnerNotificationId = partnerNotificationId;
        this.title = title;
        this.body = body;
        this.sentAgo = sentAgo;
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

    public String getSentAgo() {
        return sentAgo;
    }

    public void setSentAgo(String sentAgo) {
        this.sentAgo = sentAgo;
    }
}