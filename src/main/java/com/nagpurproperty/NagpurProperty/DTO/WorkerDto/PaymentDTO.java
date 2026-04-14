package com.nagpurproperty.NagpurProperty.DTO.WorkerDto;

import java.time.LocalDate;

public class PaymentDTO {
    private LocalDate paymentDate;
    private Double amountPaid;
    private String remark;

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public Double getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(Double amountPaid) {
        this.amountPaid = amountPaid;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}