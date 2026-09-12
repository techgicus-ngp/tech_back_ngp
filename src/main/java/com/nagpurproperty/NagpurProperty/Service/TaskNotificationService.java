package com.nagpurproperty.NagpurProperty.Service;


import com.google.firebase.messaging.FirebaseMessagingException;
import com.nagpurproperty.NagpurProperty.Entity.DeviceToken;
import com.nagpurproperty.NagpurProperty.Repository.DeviceTokenRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskNotificationService {


    private FirebaseMessagingService firebaseMessagingService;
    private NotificationService notificationService;
    private DeviceTokenRepository deviceTokenRepository;

    private static final Logger log = LoggerFactory.getLogger(TaskNotificationService.class);

    @Autowired
    public TaskNotificationService(FirebaseMessagingService firebaseMessagingService, NotificationService notificationService, DeviceTokenRepository deviceTokenRepository) {
        this.firebaseMessagingService = firebaseMessagingService;
        this.notificationService = notificationService;
        this.deviceTokenRepository = deviceTokenRepository;
    }

    public void sendNotificationToUser(Long ownerId, String ownerType, String title, String body, LocalDateTime sentAt,
                                       Long taskId) {

        List<DeviceToken> deviceTokens = deviceTokenRepository.findByOwnerIdAndOwnerType(ownerId,ownerType.trim().toUpperCase());

        for (DeviceToken deviceToken : deviceTokens){
            try {
                firebaseMessagingService.sendNotificationAsync(deviceToken.getFcmToken(),title,body);
            } catch (FirebaseMessagingException e) {
                log.error("FCM Error: {}", e.getMessage());
                log.error("Details: {}", e);
            }
        }

        notificationService.sendNotificationToUserForTaskNotification(ownerId,ownerType,title,body,sentAt,taskId);
    }


}
