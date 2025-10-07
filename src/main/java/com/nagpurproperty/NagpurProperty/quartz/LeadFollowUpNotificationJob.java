//package com.nagpurproperty.NagpurProperty.quartz;
//
//import com.google.firebase.messaging.FirebaseMessagingException;
//import com.nagpurproperty.NagpurProperty.Entity.DeviceToken;
//import com.nagpurproperty.NagpurProperty.Entity.enumeration.FollowUpType;
//import com.nagpurproperty.NagpurProperty.Repository.DeviceTokenRepository;
//import com.nagpurproperty.NagpurProperty.Service.FirebaseMessagingService;
//import com.nagpurproperty.NagpurProperty.Service.NotificationService;
//import org.quartz.Job;
//import org.quartz.JobDataMap;
//import org.quartz.JobExecutionContext;
//import org.quartz.JobExecutionException;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.scheduling.quartz.QuartzJobBean;
//import org.springframework.stereotype.Component;
//import software.amazon.awssdk.services.s3.endpoints.internal.Value;
//
//import java.time.LocalDateTime;
//import java.util.Arrays;
//import java.util.List;
//import java.util.stream.Collectors;
//
//
//// this class is used to run a specific task (send notification) at the excatct time
//// you schedule it.
//
//@Component
//public class FollowUpNotificationJob extends QuartzJobBean {
//
//        @Autowired
//        private DeviceTokenRepository deviceTokenRepository;
//
//        @Autowired
//        private FirebaseMessagingService firebaseMessagingService;
//
//        @Autowired
//        private NotificationService notificationService;
//
//    @Override
//    protected void executeInternal(JobExecutionContext context) throws JobExecutionException {
//
//        //        // jobExecutionContext gives info about when it's running.
//
//        // JobDataMap is like a Map (key-value pairs).
//        // JobDataMap carrries extra info like leadId,name,device toke - passed
//        // while scheduling the job.
//       // JobDataMap used to pass data like (leadId, deviceToken) to the job
//        JobDataMap dataMap = context.getMergedJobDataMap();
//
//        Long leadId = dataMap.getLong("leadId");
//        String leadName = dataMap.getString("leadName");
//        Long ownerId = dataMap.getLong("ownerId");
//        String ownerType = dataMap.getString("ownerType");
//        String followUpType = dataMap.getString("followUpType");
//        String followUpTime = dataMap.getString("followUpTime");
//
//        try {
//            // Get FCM Token from your device token repo
//            List<DeviceToken> deviceTokens = deviceTokenRepository.findByOwnerIdAndOwnerType(ownerId,ownerType);
//
//            String formattedFollowUpType = formatEnum(FollowUpType.valueOf(followUpType));
//
//            String title = "⏰ Follow-up Reminder";
//
//            String message = String.format(
//                    "🔔 You have a %s follow-up with lead '%s' scheduled for %s.",
//                    formattedFollowUpType, leadName, followUpTime
//            );
//
//
//
//            for (DeviceToken deviceToken : deviceTokens) {
//
//                if (deviceToken !=null && deviceToken.getFcmToken()!= null) {
//
//                    try {
//
//                        firebaseMessagingService.sendNotification(
//                                deviceToken.getFcmToken(),
//                                title,
//                                message
//                        );
//                    }
//                    catch (FirebaseMessagingException exception){
//                        exception.printStackTrace();
//                    }
//
//
//                }
//            }
//
//            notificationService.sendNotificationToUserForLeadNotification(ownerId,ownerType,title,message,LocalDateTime.now(),leadId);
//
//        } catch (Exception e) {
//            throw new JobExecutionException("Failed to send follow-up notification", e);
//        }
//    }
//
//
//public static String formatEnum(Enum<?> e) {
//    return Arrays.stream(e.name().split("_"))
//            .map(word -> word.charAt(0) + word.substring(1).toLowerCase())
//            .collect(Collectors.joining(" "));
//}
//}


package com.nagpurproperty.NagpurProperty.quartz;

import com.google.firebase.messaging.FirebaseMessagingException;
import com.nagpurproperty.NagpurProperty.Entity.DeviceToken;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.FollowUpType;
import com.nagpurproperty.NagpurProperty.Repository.DeviceTokenRepository;
import com.nagpurproperty.NagpurProperty.Service.FirebaseMessagingService;
import com.nagpurproperty.NagpurProperty.Service.NotificationService;
import org.quartz.JobDataMap;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.quartz.QuartzJobBean;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


// this class is used to run a specific task (send notification) at the excatct time
// you schedule it.

// this class is extend with abstract class quartzJobBeans
// which contain the method executeInternal() which invoke by schedular whe job trigger and this method execute acutal task which are schedule.


@Component
public class LeadFollowUpNotificationJob extends QuartzJobBean {

    @Autowired
    private DeviceTokenRepository deviceTokenRepository;

    @Autowired
    private FirebaseMessagingService firebaseMessagingService;

    @Autowired
    private NotificationService notificationService;

    private final static Logger logger = LoggerFactory.getLogger(LeadFollowUpNotificationJob.class);


    @Override
    protected void executeInternal(JobExecutionContext context) throws JobExecutionException {

        //        // jobExecutionContext gives info about when it's running.

        // JobDataMap is like a Map (key-value pairs).
        // JobDataMap carrries extra info like leadId,name,device toke - passed
        // while scheduling the job.
        // JobDataMap used to pass data like (leadId, deviceToken) to the job
        JobDataMap dataMap = context.getMergedJobDataMap();

        logger.info("The quart shedulaer should be run ");

        Long leadId = dataMap.getLong("leadId");
        String leadName = dataMap.getString("leadName");
        Long ownerId = dataMap.getLong("ownerId");
        String ownerType = dataMap.getString("ownerType");
        String followUpType = dataMap.getString("followUpType");
        String followUpTime = dataMap.getString("followUpTime");
        Long leadLogId = dataMap.getLong("leadLogId");
        String projectName = dataMap.getString("projectName");

        logger.info("Owner id : "+ownerId);
        logger.info("owner type is : "+ownerType);

        try {
            // Get FCM Token from your device token repo
            List<DeviceToken> deviceTokens = deviceTokenRepository.findByOwnerIdAndOwnerType(ownerId,ownerType.trim().toUpperCase());

            String formattedFollowUpType = formatEnum(FollowUpType.valueOf(followUpType));

            String title = "⏰ Follow-up Reminder";

//            String message = String.format(
//                    "🔔 You have a %s follow-up with lead '%s' scheduled for %s.",
//                    formattedFollowUpType, leadName, followUpTime
//            );

            String message = String.format(
                    "🔔 %s follow-up for %s - Lead: '%s'- scheduled: for %s.",
                    formattedFollowUpType,projectName,leadName, followUpTime
            );

            for (DeviceToken deviceToken : deviceTokens) {

                logger.info("device token is : "+deviceToken.getFcmToken());

                if (deviceToken !=null && deviceToken.getFcmToken()!= null) {

                    try {

                        firebaseMessagingService.sendNotification(
                                deviceToken.getFcmToken(),
                                title,
                                message
                        );
                    }
                    catch (FirebaseMessagingException exception){
                        exception.printStackTrace();
                    }


                }
            }

            notificationService.sendNotificationToUserForLeadNotification(ownerId,ownerType,title,message,LocalDateTime.now(),leadId,leadLogId);

        } catch (Exception e) {
            throw new JobExecutionException("Failed to send follow-up notification", e);
        }
    }


    public static String formatEnum(Enum<?> e) {
        return Arrays.stream(e.name().split("_"))
                .map(word -> word.charAt(0) + word.substring(1).toLowerCase())
                .collect(Collectors.joining(" "));
    }
}