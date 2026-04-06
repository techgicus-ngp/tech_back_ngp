package com.nagpurproperty.NagpurProperty.DTO.EngineerDto.request;


import java.math.BigDecimal;
import java.time.LocalDate;

public class EngineerPaymentRequest {

    private Long engineerId;

    // First day of the payment month e.g. 2025-03-01
    private LocalDate paymentMonth;

    // Amount being paid now (can be partial)
    private BigDecimal amountPaid;

    private String remarks;

    public Long getEngineerId() { return engineerId; }
    public void setEngineerId(Long engineerId) { this.engineerId = engineerId; }

    public LocalDate getPaymentMonth() { return paymentMonth; }
    public void setPaymentMonth(LocalDate paymentMonth) { this.paymentMonth = paymentMonth; }

    public BigDecimal getAmountPaid() { return amountPaid; }
    public void setAmountPaid(BigDecimal amountPaid) { this.amountPaid = amountPaid; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
}