package com.nagpurproperty.NagpurProperty.Entity;


import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class PartnerFcmToken {

      @Id
      @GeneratedValue(strategy = GenerationType.IDENTITY)
      private Long partnerFcmTokenId;

      @Column(nullable = false,unique = true)
      private String fcmToken;


      @ManyToOne
      @JoinColumn(name = "partner_id",nullable = false)
      private Partner partner;


      private LocalDateTime createdAt = LocalDateTime.now();

    public PartnerFcmToken() {
    }

    public PartnerFcmToken(Long partnerFcmTokenId, String fcmToken, Partner partner, LocalDateTime createdAt) {
        this.partnerFcmTokenId = partnerFcmTokenId;
        this.fcmToken = fcmToken;
        this.partner = partner;
        this.createdAt = createdAt;
    }

    public Long getPartnerFcmTokenId() {
        return partnerFcmTokenId;
    }

    public void setPartnerFcmTokenId(Long partnerFcmTokenId) {
        this.partnerFcmTokenId = partnerFcmTokenId;
    }

    public String getFcmToken() {
        return fcmToken;
    }

    public void setFcmToken(String fcmToken) {
        this.fcmToken = fcmToken;
    }

    public Partner getPartner() {
        return partner;
    }

    public void setPartner(Partner partner) {
        this.partner = partner;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}