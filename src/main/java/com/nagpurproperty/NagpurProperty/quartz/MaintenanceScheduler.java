package com.nagpurproperty.NagpurProperty.quartz;

import com.google.firebase.messaging.FirebaseMessagingException;
import com.nagpurproperty.NagpurProperty.Entity.*;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.MachineUsageType;
import com.nagpurproperty.NagpurProperty.Repository.*;
import com.nagpurproperty.NagpurProperty.Service.FirebaseMessagingService;
import com.nagpurproperty.NagpurProperty.Service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@EnableScheduling
public class MaintenanceScheduler {

    @Autowired
    private MaintenanceRepository maintenanceRepository;

    @Autowired
    private MachineDailyUsageRepository usageRepository;

    @Autowired
    private SuperEnginnerRepository superEnginnerRepository;

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private DeviceTokenRepository deviceTokenRepository;

    @Autowired
    private FirebaseMessagingService firebaseMessagingService;

    @Autowired
    private NotificationService notificationService;

    @Autowired
    private EMINotificationService taskNotificationService;




    @Scheduled(cron = "0 54 17 * * *")
    public void sendMaintenanceNotification() throws FirebaseMessagingException {

        System.out.println("MaintenanceScheduler triggered");

        List<Maintenance> maintenances =
                maintenanceRepository.findByStatus("PENDING");

        for (Maintenance maintenance : maintenances) {

            AddMachine machine = maintenance.getMachine();

            Double totalValue;

            if (maintenance.getUsageType() == MachineUsageType.PER_KM) {

                totalValue = usageRepository.getTotalUsage(machine.getId());

            } else {

                totalValue = usageRepository.getTotalWorkingHours(machine.getId());
            }

            if (totalValue == null || totalValue < maintenance.getTriggerValue()) {
                continue;
            }

            String message =
                    "⚠ Machine Maintenance Alert\n" +
                            "Machine: " + machine.getModel() + "\n" +
                            "Type: " + maintenance.getUsageType() + "\n" +
                            "Target: " + maintenance.getTriggerValue() + "\n" +
                            "Current: " + totalValue + "\n\n" +
                            "🚧 Your machine is in maintenance.";

            notifyUsers(superEnginnerRepository.findAll(), "SuperEngineer", message, machine.getId());
            notifyUsers(adminRepository.findAll(), "Admin", message, machine.getId());
        }
    }
//
//    @Scheduled(cron = "0 54 17 * * *")
//    public void sendMaintenanceNotification() throws FirebaseMessagingException {
//
//        System.out.println("MaintenanceScheduler triggered");
//
//
//        List<Maintenance> maintenances =
//                maintenanceRepository.findByStatus("PENDING");
//
//        for (Maintenance maintenance : maintenances) {
//
//            AddMachine machine = maintenance.getMachine();
//            Double totalValue;
//
////            if (maintenance.getUsageType() == MachineUsageType.PER_KM) {
////                totalValue = usageRepository.getTotalKm(machine.getId());
////            } else {
////                totalValue = usageRepository.getTotalHours(machine.getId());
////            }
//
//            if (maintenance.getUsageType() == MachineUsageType.PER_KM) {
//                totalValue = usageRepository.getTotalUsage(machine.getId());
//            } else {
//                totalValue = usageRepository.getTotalUsage(machine.getId());
//            }
//
//
//
//            if (totalValue == null || totalValue < maintenance.getTriggerValue()) {
//                continue;
//            }
//
//            String message =
//                    "⚠ Machine Maintenance Alert\n" +
//                    "Machine: " + machine.getModel()  + "\n" +
//                    "Type: " + maintenance.getUsageType() + "\n" +
//                    "Target: " + maintenance.getTriggerValue() + "\n" +
//                    "Current: " + totalValue + "\n\n" +
//                    "🚧 Your machine is in maintenance.";
//
//            notifyUsers(superEnginnerRepository.findAll(), "SuperEngineer", message, machine.getId());
//            notifyUsers(adminRepository.findAll(), "Admin", message, machine.getId());
//        }
//    }

    private <T> void notifyUsers(List<T> users,
                                 String role,
                                 String message,
                                 Long machineId)
            throws FirebaseMessagingException {

        for (T user : users) {

            Long userId = null;

            if (user instanceof SuperEnginner) {
                userId = ((SuperEnginner) user).getId();
            } else if (user instanceof Admin) {
                userId = ((Admin) user).getId();
            }

            if (userId == null) continue;

            boolean alreadySent = notificationService
                    .existsByUserAndMachine(userId, role, machineId);

            if (alreadySent) continue;

            List<DeviceToken> deviceTokens =
                    deviceTokenRepository.findByOwnerIdAndOwnerType(userId, role);

            for (DeviceToken token : deviceTokens) {
                firebaseMessagingService.sendNotification(
                        token.getFcmToken(),
                        "Machine Maintenance Alert",
                        message
                );
            }

            taskNotificationService.sendNotificationToUser1(
                    userId,
                    role,
                    "Machine Maintenance Alert",
                    message,
                    LocalDateTime.now(),
                    machineId
            );
        }
    }
}
