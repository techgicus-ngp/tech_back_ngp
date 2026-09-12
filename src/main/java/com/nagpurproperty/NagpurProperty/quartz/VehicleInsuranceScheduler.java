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
public class VehicleInsuranceScheduler {

    @Autowired
    private VehicleInsuranceRepository vehicleInsuranceRepository;

    @Autowired
    private SuperEnginnerRepository superEnginnerRepository;

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private HeadRepository headRepository;

    @Autowired
    private DeviceTokenRepository deviceTokenRepository;

    @Autowired
    private FirebaseMessagingService firebaseMessagingService;

    @Autowired
    private NotificationService notificationService;  // save in DB


    @Autowired
    private EMINotificationService taskNotificationService;


//    @Scheduled(cron = "0 0 9 * * *")   // Everyday at 9 AM
@Scheduled(cron = "0 26 15 * * *")   // Everyday at 9 AM
public void sendInsuranceExpiryReminder() throws FirebaseMessagingException {

        List<VehicleInsurance> list = vehicleInsuranceRepository.findAll();
        LocalDate today = LocalDate.now();

        for (VehicleInsurance insurance : list) {

            if (insurance.getEndDate() == null) continue;

            long daysLeft = ChronoUnit.DAYS.between(today, insurance.getEndDate());

            if (daysLeft <= 15 && daysLeft >= 0) {

                String message =
                        "Vehicle Insurance Reminder\n" +
                                "Machine: " + insurance.getMechineName() + "\n" +
                                "Insurance Company: " + insurance.getInsuranceCompanyName() + "\n" +
                                "Expiry Date: " + insurance.getEndDate() + "\n" +
                                "Days Left: " + daysLeft + "\n\n" +
                                "⚠ Your vehicle insurance will expire soon!";

                notifyUsers(superEnginnerRepository.findAll(), "SuperEngineer", message);
                notifyUsers(adminRepository.findAll(), "Admin", message);
                notifyUsers(headRepository.findAll(), "Head", message);
            }
        }
    }

    private <T> void notifyUsers(List<T> users, String role, String message)
            throws FirebaseMessagingException {

        for (T user : users) {

            Long userId = null;

            if (user instanceof SuperEnginner) {
                userId = ((SuperEnginner) user).getId();

            } else if (user instanceof Admin) {
                userId = ((Admin) user).getId();

            } else if (user instanceof Head) {
                userId = ((Head) user).getHeadId();
            }

            if (userId == null) continue;

            // Fetch device tokens
            List<DeviceToken> deviceTokens =
                    deviceTokenRepository.findByOwnerIdAndOwnerType(userId, role);

            for (DeviceToken token : deviceTokens) {
                firebaseMessagingService.sendNotification(
                        token.getFcmToken(),
                        "Vehicle Insurance Expiry",
                        message
                );
            }

            // Save to DB
            taskNotificationService.sendNotificationToUser(
                    userId,
                    role,
                    "Vehicle Insurance Expiry",
                    message,
                    LocalDateTime.now()
            );
        }
    }
}
