package com.nagpurproperty.NagpurProperty.Controller;


import com.nagpurproperty.NagpurProperty.DTO.NotificationDto.NotificationResponse;
import com.nagpurproperty.NagpurProperty.Entity.Notification;
import com.nagpurproperty.NagpurProperty.Repository.NotificationRepository;
import com.nagpurproperty.NagpurProperty.Service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api")
public class NotificationController {

       @Autowired
       private NotificationService notificationService;


       @GetMapping("/get/count/unread/notification")
       @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head','SuperEngineer','Employee')")
       public Integer countUnreadNotificationOfUser(@RequestParam Long userId,@RequestParam String userType){
         return notificationService.countUnreadNotificationOfUser(userId,userType);
       }


       @GetMapping("/all-notification")
       @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Head','Employee')")
       public List<NotificationResponse> getAllNotificationOfUser(@RequestParam Long userId,@RequestParam String userType){
          return notificationService.getAllNotificationOfUser(userId,userType);
       }




}