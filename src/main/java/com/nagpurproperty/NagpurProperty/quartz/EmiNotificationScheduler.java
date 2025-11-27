package com.nagpurproperty.NagpurProperty.quartz;

import com.google.firebase.messaging.FirebaseMessagingException;
import com.nagpurproperty.NagpurProperty.Entity.*;
import com.nagpurproperty.NagpurProperty.Repository.*;
import com.nagpurproperty.NagpurProperty.Service.FirebaseMessagingService;
import com.nagpurproperty.NagpurProperty.Service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Component
@EnableScheduling
public class EmiNotificationScheduler {


    @Autowired
    private MachineEmiRepository machineEmiRepository;

    @Autowired
    private SuperEnginnerRepository superEnginnerRepository;

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private HeadRepository headRepository;

    @Autowired
    private EMINotificationService taskNotificationService;

    @Autowired
    private DeviceTokenRepository deviceTokenRepository;

    @Autowired
    private FirebaseMessagingService firebaseMessagingService;

    @Scheduled(cron = "0 0 9 * * *")  // everyday at 09:00 AM
      //@Scheduled(cron = "0 24 14 * * *")
    public void sendEmiReminder() throws FirebaseMessagingException {

        List<MachineEmi> emiList = machineEmiRepository.findAll();
        LocalDate today = LocalDate.now();

        for (MachineEmi emi : emiList) {

            if (emi.getEmiDate() == null) continue;

            long daysLeft = ChronoUnit.DAYS.between(today, emi.getEmiDate());

            if (daysLeft <= 7 && daysLeft >= 0) {

                String message =
                        "EMI Reminder\n" +
                                "Machine: " + emi.getMachine().getMachineName() + "\n" +
                                "EMI Date: " + emi.getEmiDate() + "\n" +
                                "Days Left: " + daysLeft;

                // Notify all roles
                notifyUsers(superEnginnerRepository.findAll(), "SuperEngineer", message);
                notifyUsers(adminRepository.findAll(), "Admin", message);
                notifyUsers(headRepository.findAll(), "Head", message);
            }
        }
    }

    private <T> void notifyUsers(List<T> users, String role, String message) throws FirebaseMessagingException {
        for (T user : users) {
            Long userId = null;

            if (user instanceof SuperEnginner) {
                userId = ((SuperEnginner) user).getId();
             List<DeviceToken> deviceTokens =   deviceTokenRepository.findByOwnerIdAndOwnerType(userId,role);
             for (DeviceToken deviceToken1 : deviceTokens){
                 firebaseMessagingService.sendNotification(deviceToken1.getFcmToken(),"EMI Reminder",
                         message);
             }
            } else if (user instanceof Admin) {
                userId = ((Admin) user).getId();
                List<DeviceToken> deviceTokens =   deviceTokenRepository.findByOwnerIdAndOwnerType(userId,role);
                for (DeviceToken deviceToken1 : deviceTokens){
                    firebaseMessagingService.sendNotification(deviceToken1.getFcmToken(),"EMI Reminder",
                            message);
                }
            } else if (user instanceof Head) {
                userId = ((Head) user).getHeadId();
                List<DeviceToken> deviceTokens =   deviceTokenRepository.findByOwnerIdAndOwnerType(userId,role);
                for (DeviceToken deviceToken1 : deviceTokens){
                    firebaseMessagingService.sendNotification(deviceToken1.getFcmToken(),"EMI Reminder",
                            message);
                }
            }

            if (userId != null) {
                taskNotificationService.sendNotificationToUser(
                        userId,
                        role,
                        "EMI Reminder",
                        message,
                        LocalDateTime.now()

                );
            }
        }
    }

}
