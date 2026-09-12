package com.nagpurproperty.NagpurProperty.DTO.NotificationDto;



public class NotificationResponse {

    private Long notificationId;

    private String title;

    private String body;

    private String sentAgo;

    private Long leadId;

    private Long leadLogId;

    public NotificationResponse() {
    }

    public NotificationResponse(Long notificationId, String title, String body, String sentAgo, Long leadId, Long leadLogId) {
        this.notificationId = notificationId;
        this.title = title;
        this.body = body;
        this.sentAgo = sentAgo;
        this.leadId = leadId;
        this.leadLogId = leadLogId;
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

    public String getSentAgo() {
        return sentAgo;
    }

    public void setSentAgo(String sentAgo) {
        this.sentAgo = sentAgo;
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
}