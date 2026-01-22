package com.nagpurproperty.NagpurProperty.quartz;

import com.google.firebase.messaging.FirebaseMessagingException;
import com.nagpurproperty.NagpurProperty.Entity.Notification;
import com.nagpurproperty.NagpurProperty.Repository.NotificationRepository;
import com.nagpurproperty.NagpurProperty.Service.FirebaseMessagingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
@Service
public class  EMINotificationService {
    @Autowired
    private NotificationRepository notificationRepository;

    @Autowired
    private FirebaseMessagingService firebaseMessagingService;


    public void sendNotificationToUser(Long userId,
                                       String role,
                                       String title,
                                       String message,
                                       LocalDateTime dateTime) {



        Notification notification = new Notification();

        notification.setOwnerId(userId);
        notification.setOwnerType(role);
        notification.setTitle(title);
        notification.setBody(message);
        notification.setSentAt(dateTime);


        notificationRepository.save(notification);
    }

    public void sendNotificationToUser1(Long userId,
                                       String role,
                                       String title,
                                       String message,
                                       LocalDateTime dateTime,
                                       Long machineId) {



        Notification notification = new Notification();

        notification.setOwnerId(userId);
        notification.setOwnerType(role);
        notification.setTitle(title);
        notification.setBody(message);
        notification.setSentAt(dateTime);
        notification.setMachineId(machineId);


        notificationRepository.save(notification);
    }
}
