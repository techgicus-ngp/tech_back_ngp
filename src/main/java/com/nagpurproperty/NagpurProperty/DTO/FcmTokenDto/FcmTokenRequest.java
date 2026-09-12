package com.nagpurproperty.NagpurProperty.DTO.FcmTokenDto;

public class FcmTokenRequest {
    private Long userId;
    private String fcmToken;

    public FcmTokenRequest() {
    }

    public FcmTokenRequest(Long userId, String fcmToken) {
        this.userId = userId;
        this.fcmToken = fcmToken;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getFcmToken() {
        return fcmToken;
    }

    public void setFcmToken(String fcmToken) {
        this.fcmToken = fcmToken;
    }
}