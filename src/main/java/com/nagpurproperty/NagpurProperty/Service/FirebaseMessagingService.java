
package com.nagpurproperty.NagpurProperty.Service;


import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingException;
import com.google.firebase.messaging.Message;
import com.google.firebase.messaging.Notification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class FirebaseMessagingService {

    @Autowired
    private FirebaseMessaging firebaseMessaging;

    private final static Logger logger = LoggerFactory.getLogger(FirebaseMessagingService.class);


    public void sendNotification(String token, String title, String body) throws FirebaseMessagingException {

        logger.info("inside the send notification ");

        Notification notification = Notification.builder()
                .setTitle(title)
                .setBody(body)
                .build();

        Message message = Message.builder()
                .setToken(token)
                .setNotification(notification)
                .build();

        firebaseMessaging.send(message); // Send to FCM
    }


    @Async
    public void sendNotificationAsync(String token,String title,String body)throws FirebaseMessagingException{
        sendNotification(token,title,body);
    }
}