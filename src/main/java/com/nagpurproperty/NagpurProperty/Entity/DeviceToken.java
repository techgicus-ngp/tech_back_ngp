package com.nagpurproperty.NagpurProperty.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class DeviceToken {

     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long id;

     private Long ownerId;
     private String ownerType; // OWNER_TYPE can be -> ADMIN, EMPLOYEE, HEAD,  SUPERENGINEER ,

     private String fcmToken;

    public DeviceToken() {
    }

    public DeviceToken(Long id, Long ownerId, String ownerType, String fcmToken) {
        this.id = id;
        this.ownerId = ownerId;
        this.ownerType = ownerType;
        this.fcmToken = fcmToken;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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