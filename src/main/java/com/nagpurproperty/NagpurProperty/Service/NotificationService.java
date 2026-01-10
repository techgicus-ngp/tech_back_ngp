
package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.NotificationDto.NotificationResponse;
import com.nagpurproperty.NagpurProperty.Entity.Notification;
import com.nagpurproperty.NagpurProperty.Repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;


    public void sendNotificationToUserForLeadNotification(Long ownerId, String ownerType,
                                                          String title, String body, LocalDateTime sentAt, Long leadId, Long leadLogId){

        Notification notification = new Notification();
        notification.setOwnerId(ownerId);
        notification.setOwnerType(ownerType);
        notification.setTitle(title);
        notification.setBody(body);
        notification.setSentAt(sentAt);
        notification.setLeadId(leadId);
        notification.setLeadLogId(leadLogId);

        notificationRepository.save(notification);
    }

    public void sendNotificationToUserForTaskNotification(Long ownerId, String ownerType,
                                                          String title, String body, LocalDateTime sentAt, Long taskId){

        Notification notification = new Notification();
        notification.setOwnerId(ownerId);
        notification.setOwnerType(ownerType);
        notification.setTitle(title);
        notification.setBody(body);
        notification.setSentAt(sentAt);
        notification.setTaskId(taskId);

        notificationRepository.save(notification);
    }


    public Integer countUnreadNotificationOfUser(Long userId,String userType){

        Integer countUnReadNotification = notificationRepository.countByOwnerIdAndOwnerTypeAndIsReadFalse(userId,userType.trim().toUpperCase());

        return countUnReadNotification;
    }


    public List<NotificationResponse> getAllNotificationOfUser(Long userId,String userType){

        List<Notification> notifications = notificationRepository.findAllByOwnerIdAndOwnerTypeOrderBySentAtDesc(userId,userType.trim().toUpperCase());

        notifications.forEach(
                notification -> {
                    if (!notification.isRead()){
                        notification.setRead(true);
                    }
                }
        );

        notificationRepository.saveAll(notifications);

        List<NotificationResponse> notificationResponses = notifications
                .stream()
                .map(notification -> {
                    NotificationResponse notificationResponse = new NotificationResponse();
                    notificationResponse.setNotificationId(notification.getNotificationId());
                    notificationResponse.setTitle(notification.getTitle());
                    notificationResponse.setBody(notification.getBody());
                    notificationResponse.setSentAgo(convertLocalDateTimeIntoMinuHourAndDays(notification.getSentAt()));
                    notificationResponse.setLeadId(notification.getLeadId());
                    notificationResponse.setLeadLogId(notification.getLeadLogId());

                    return notificationResponse;
                }).toList();

        return notificationResponses;
    }



    public String deleteNotificationByLeadId(Long leadId){
        notificationRepository.deleteAllByLeadId(leadId);
        return "All notification with lead id "+leadId+" is delete succefully.";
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

    public boolean existsByUserAndMachine(Long userId,
                                          String role,
                                          Long machineId) {

        return notificationRepository
                .existsByOwnerIdAndOwnerTypeAndMachineId(userId, role, machineId);
    }

}