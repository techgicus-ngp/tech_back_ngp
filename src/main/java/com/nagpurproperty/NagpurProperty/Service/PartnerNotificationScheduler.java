package com.nagpurproperty.NagpurProperty.Service;


import com.google.firebase.messaging.FirebaseMessagingException;
import com.nagpurproperty.NagpurProperty.Entity.LandTransaction;
import com.nagpurproperty.NagpurProperty.Entity.Partner;
import com.nagpurproperty.NagpurProperty.Entity.PartnerNotification;
import com.nagpurproperty.NagpurProperty.Repository.LandTransactionRepository;
import com.nagpurproperty.NagpurProperty.Repository.PartnerFcmTokenRepository;
import com.nagpurproperty.NagpurProperty.Repository.PartnerNotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class PartnerNotificationScheduler {

    private LandTransactionRepository landTransactionRepository;

    private PartnerFcmTokenRepository partnerFcmTokenRepository;

    private FirebaseMessagingService firebaseMessagingService;

    private FcmTokenService fcmTokenService;

    private PartnerNotificationRepository partnerNotificationRepository;

    @Autowired
    public PartnerNotificationScheduler(LandTransactionRepository landTransactionRepository, PartnerFcmTokenRepository partnerFcmTokenRepository, FirebaseMessagingService firebaseMessagingService, FcmTokenService fcmTokenService, PartnerNotificationRepository partnerNotificationRepository) {
        this.landTransactionRepository = landTransactionRepository;
        this.partnerFcmTokenRepository = partnerFcmTokenRepository;
        this.firebaseMessagingService = firebaseMessagingService;
        this.fcmTokenService = fcmTokenService;
        this.partnerNotificationRepository = partnerNotificationRepository;
    }

    @Scheduled(cron = "0 28 17 * * *")  // run 12 pm daily
    // @Scheduled(cron = "0 13 17 * * *") // run at 3:00 pm
    public void sendUpcomingPaymentReminder(){
        System.out.println("Reminder task execute at : "+ LocalDateTime.now());
        LocalDate today = LocalDate.now();


        List<LandTransaction> dueTransactions = landTransactionRepository.findPaymentsDueIn(today);


        for (LandTransaction landTransaction : dueTransactions){
            Partner partner = landTransaction.getPartner();

            List<String> partnerFcmTokens = fcmTokenService.getFcmTokenByPartnerEmail(partner.getEmail());

            String title = "Upcoming Payment Reminder";

            String message;
            long daysLeft = ChronoUnit.DAYS.between(today,landTransaction.getNextPaymentDateForPartner());

            if (daysLeft == 0) {
                message = "Your payment of ₹" + landTransaction.getNextPaymentAmountForPartner() +
                        " is due today. Please make the payment at your earliest convenience.";
            } else if (daysLeft > 0) {
                message = "Reminder: Your payment of ₹" + landTransaction.getNextPaymentAmountForPartner() +
                        " is due in " + daysLeft + " day" + (daysLeft > 1 ? "s" : "") +
                        ", on " + landTransaction.getNextPaymentDateForPartner() + ". Please ensure timely payment.";
            } else {
                message = "Your payment of ₹" + landTransaction.getNextPaymentAmountForPartner() +
                        " was due on " + landTransaction.getNextPaymentDateForPartner() +
                        ". Please make the payment if it's still pending.";
            }
            for (String token : partnerFcmTokens){

                try {
                    firebaseMessagingService.sendNotification(token,title,message);
                }catch (FirebaseMessagingException exception){
                    throw new RuntimeException(exception);
                }
            }

            PartnerNotification partnerNotification = new PartnerNotification();
            partnerNotification.setPartner(partner);
            partnerNotification.setRead(false);
            partnerNotification.setBody(message);
            partnerNotification.setTitle(title);
            partnerNotification.setSentAt(LocalDateTime.now());

            partnerNotificationRepository.save(partnerNotification);
        }


    }
}