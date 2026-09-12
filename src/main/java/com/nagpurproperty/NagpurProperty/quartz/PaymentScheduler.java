package com.nagpurproperty.NagpurProperty.quartz;


import com.nagpurproperty.NagpurProperty.Service.EngineerPaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.ZoneId;

@Component
@RequiredArgsConstructor
public class PaymentScheduler {

    private final EngineerPaymentService engineerPaymentService;

    @Scheduled(cron = "0 0 0 1 * *") // Runs at midnight on 1st of every month
    public void scheduleMonthlyPayments() {
        LocalDate previousMonth = LocalDate.now(ZoneId.of("Asia/Kolkata")).minusMonths(1);
        int month = previousMonth.getMonthValue();
        int year  = previousMonth.getYear();

        System.out.println("Running payment generation for: " + month + "/" + year);
        engineerPaymentService.generatePaymentForAll(month, year);
    }
}
