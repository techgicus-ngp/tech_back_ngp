package com.nagpurproperty.NagpurProperty.Service;


import com.nagpurproperty.NagpurProperty.DTO.NotificationDto.PartnerNotificationResponse;
import com.nagpurproperty.NagpurProperty.Entity.Partner;
import com.nagpurproperty.NagpurProperty.Entity.PartnerNotification;
import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
import com.nagpurproperty.NagpurProperty.Repository.PartnerNotificationRepository;
import com.nagpurproperty.NagpurProperty.Repository.PartnerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PartnerNotificationService {


         private PartnerNotificationRepository partnerNotificationRepository;

         private PartnerRepository partnerRepository;

    @Autowired
    public PartnerNotificationService(PartnerNotificationRepository partnerNotificationRepository, PartnerRepository partnerRepository) {
        this.partnerNotificationRepository = partnerNotificationRepository;
        this.partnerRepository = partnerRepository;
    }

    public Integer getCountOfUnreadPartnerNotification(Long partnerId){

        Partner partner = partnerRepository.findById(partnerId)
                .orElseThrow(()-> new ResourceNotFoundException("Partner with id : "+partnerId+" is not found"));

       Integer partnerUnreadNotification = partnerNotificationRepository.countByPartnerAndIsReadFalse(partner);

       return partnerUnreadNotification;
    }


    public List<PartnerNotificationResponse> getAllNoticationByPartnerId(Long partnerId){

        Partner partner = partnerRepository.findById(partnerId)
                .orElseThrow(()-> new ResourceNotFoundException("Partner with id : "+partnerId+" is not found"));

        List<PartnerNotification> partnerNotifications = partnerNotificationRepository.findByPartnerOrderBySentAtDesc(partner);

         partnerNotifications.forEach(
                 partnerNotification -> {
                     if (!partnerNotification.isRead()){
                         partnerNotification.setRead(true);
                     }
                 }
         );

         partnerNotificationRepository.saveAll(partnerNotifications);

         List<PartnerNotificationResponse> partnerNotificationRespons = partnerNotifications.stream()
                 .map(partnerNotification -> {
                     PartnerNotificationResponse partnerNotificationResponse = new PartnerNotificationResponse();
                     partnerNotificationResponse.setPartnerNotificationId(partnerNotification.getPartnerNotificationId());
                     partnerNotificationResponse.setTitle(partnerNotification.getTitle());
                     partnerNotificationResponse.setBody(partnerNotification.getBody());
                     partnerNotificationResponse.setSentAgo(convertLocalDateTimeIntoMinuHourAndDays(partnerNotification.getSentAt()));

                     return partnerNotificationResponse;
                 }).toList();

         return partnerNotificationRespons;
    }


    public String convertLocalDateTimeIntoMinuHourAndDays(LocalDateTime sentAt){
        if (sentAt == null) return "";

        LocalDateTime now = LocalDateTime.now();
        Duration duration = Duration.between(sentAt,now);

        long seconds = duration.getSeconds();
        long minutes = duration.toMinutes();
        long hours = duration.toHours();
        long days = duration.toDays();
        long weeks = days / 7 ;
        
        if (seconds < 60){
            return "Just Now";
        } else if (minutes < 60) {
            return minutes+"m";
        } else if (hours < 24) {
            return hours + "h";
        } else if (days<7) {
            return days+"d";
        } else if (weeks >= 1 && weeks<=4) {
            return weeks+"w";
        }else {
            return "m";
        }

    }
}