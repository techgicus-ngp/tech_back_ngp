
package com.nagpurproperty.NagpurProperty.Service;


import com.google.firebase.FirebaseApp;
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


    public void sendNotification(String token, String title, String body)  {

        logger.info("inside the send notification ");

        logger.info("Sending push to token: " + token);

//        FirebaseMessaging firebaseMessaging = FirebaseMessaging.getInstance();
//        logger.info("Backend Project ID: " + FirebaseApp.getInstance().getOptions().getProjectId());

        Notification notification = Notification.builder()
                .setTitle(title)
                .setBody(body)
                .build();

        Message message = Message.builder()
                .setToken(token)
                .setNotification(notification)
                .build();

        try {
            firebaseMessaging.send(message); // Send to FCM
        } catch (FirebaseMessagingException e) {
           // throw new RuntimeException(e);
            logger.error("error : "+e.getMessage());
            logger.error("exception in details : "+e);
        }
    }


    @Async
    public void sendNotificationAsync(String token,String title,String body)throws FirebaseMessagingException{
        sendNotification(token,title,body);
    }
}