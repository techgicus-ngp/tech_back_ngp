package com.nagpurproperty.NagpurProperty.Controller;


import com.nagpurproperty.NagpurProperty.DTO.NotificationDto.PartnerNotificationResponse;
import com.nagpurproperty.NagpurProperty.Service.PartnerNotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PartnerNotificationController {

      private PartnerNotificationService partnerNotificationService;

    @Autowired
    public PartnerNotificationController(PartnerNotificationService partnerNotificationService) {
        this.partnerNotificationService = partnerNotificationService;
    }


    @GetMapping("/partner/{partnerId}/count/unread-notification")
    @PreAuthorize("hasRole('Partner')")
    public Integer countUnreadNotificationOfPartner(@PathVariable Long partnerId){
        return partnerNotificationService.getCountOfUnreadPartnerNotification(partnerId);
    }


    @GetMapping("/partner/{partnerId}/get/all/notification")
    @PreAuthorize("hasRole('Partner')")
    public ResponseEntity<List<PartnerNotificationResponse>> getAllNotificationOfPartner(@PathVariable Long partnerId){
      return  ResponseEntity.ok(partnerNotificationService.getAllNoticationByPartnerId(partnerId));
    }
}