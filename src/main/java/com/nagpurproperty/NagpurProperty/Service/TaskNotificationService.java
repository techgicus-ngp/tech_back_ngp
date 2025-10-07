package com.nagpurproperty.NagpurProperty.Service;


import com.google.firebase.messaging.FirebaseMessagingException;
import com.nagpurproperty.NagpurProperty.Entity.DeviceToken;
import com.nagpurproperty.NagpurProperty.Repository.DeviceTokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskNotificationService {


    private FirebaseMessagingService firebaseMessagingService;
    private NotificationService notificationService;
    private DeviceTokenRepository deviceTokenRepository;

    @Autowired
    public TaskNotificationService(FirebaseMessagingService firebaseMessagingService, NotificationService notificationService, DeviceTokenRepository deviceTokenRepository) {
        this.firebaseMessagingService = firebaseMessagingService;
        this.notificationService = notificationService;
        this.deviceTokenRepository = deviceTokenRepository;
    }

    public void sendNotificationToUser(Long ownerId, String ownerType, String title, String body, LocalDateTime sentAt,
                                       Long taskId) throws FirebaseMessagingException {

        List<DeviceToken> deviceTokens = deviceTokenRepository.findByOwnerIdAndOwnerType(ownerId,ownerType.trim().toUpperCase());

        for (DeviceToken deviceToken : deviceTokens){
            firebaseMessagingService.sendNotificationAsync(deviceToken.getFcmToken(),title,body);
        }

        notificationService.sendNotificationToUserForTaskNotification(ownerId,ownerType,title,body,LocalDateTime.now(),taskId);
    }


}
