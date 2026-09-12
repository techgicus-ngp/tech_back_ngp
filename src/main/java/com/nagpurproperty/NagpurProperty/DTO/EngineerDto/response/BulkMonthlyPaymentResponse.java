package com.nagpurproperty.NagpurProperty.DTO.EngineerDto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;



@AllArgsConstructor
@NoArgsConstructor
@Data
public class BulkMonthlyPaymentResponse {
    private LocalDate paymentMonth;
    private int totalEngineers;
    private BigDecimal totalAmountPayable;
    private BigDecimal totalAmountPaid;
    private BigDecimal totalPendingAmount;
    private List<EngineerPaymentResponse> engineerPayments;
}
