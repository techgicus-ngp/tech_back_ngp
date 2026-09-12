package com.nagpurproperty.NagpurProperty.DTO.DeviceTokenDto;

public class DeviceTokenRequest {
    private Long ownerId;
    private String ownerType;

    private String fcmToken;

    public DeviceTokenRequest() {
    }

    public DeviceTokenRequest(Long ownerId, String ownerType, String fcmToken) {
        this.ownerId = ownerId;
        this.ownerType = ownerType;
        this.fcmToken = fcmToken;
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

    public String getFcmToken() {
        return fcmToken;
    }

    public void setFcmToken(String fcmToken) {
        this.fcmToken = fcmToken;
    }
}