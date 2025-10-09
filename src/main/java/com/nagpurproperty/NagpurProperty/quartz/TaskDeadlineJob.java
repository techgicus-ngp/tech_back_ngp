package com.nagpurproperty.NagpurProperty.quartz;


import com.google.firebase.messaging.FirebaseMessagingException;
import com.nagpurproperty.NagpurProperty.Entity.DeviceToken;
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
import java.util.List;

@Component
public class TaskDeadlineJob extends QuartzJobBean {

    @Autowired
    private DeviceTokenRepository deviceTokenRepository;

    @Autowired
    private FirebaseMessagingService firebaseMessagingService;

    @Autowired
    private NotificationService notificationService;

    private static final Logger logger = LoggerFactory.getLogger(TaskDeadlineJob.class);

    @Override
    protected void executeInternal(JobExecutionContext context) throws JobExecutionException {

        logger.info("Inside the task deadline.");

        JobDataMap dataMap = context.getMergedJobDataMap();

        Long taskId = dataMap.getLong("taskId");
        String taskName = dataMap.getString("taskName");
        String assignedName = dataMap.getString("assignedName");
        Long taskCreatorId = dataMap.getLong("taskCreatorId");
        String taskCreatorType = dataMap.getString("taskCreatorType");
        String dueDate = dataMap.getString("dueDate");
        String dueTime = dataMap.getString("duetime");

        logger.info("due time is : "+dueTime);

        //get List of token of task creator
        List<DeviceToken> deviceTokens = deviceTokenRepository.findByOwnerIdAndOwnerType(taskCreatorId,taskCreatorType);

        String title = "Task Notification";

        String message = "The task '"+taskName+"',assigned to employee '"+assignedName+"',was due on "+
                dueDate+" "+dueTime+" but has not been complted within the deadline.";

        for (DeviceToken deviceToken : deviceTokens){

            if (deviceToken !=null && deviceToken.getFcmToken()!=null){
                try {
                    firebaseMessagingService.sendNotification(
                            deviceToken.getFcmToken(),
                            title,
                            message);
                } catch (FirebaseMessagingException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        notificationService.sendNotificationToUserForTaskNotification(
                taskCreatorId,taskCreatorType,title,message, LocalDateTime.now(),taskId
        );

    }
}
