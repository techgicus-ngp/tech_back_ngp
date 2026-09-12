package com.nagpurproperty.NagpurProperty.DTO.EngineerDto.response;



import com.nagpurproperty.NagpurProperty.Entity.enumeration.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class EngineerPaymentResponse {

    private Long paymentId;
    private Long engineerId;
    private String engineerName;
    private LocalDate paymentMonth;
    private double daysWorked;
    private BigDecimal salaryPerDay;
    private BigDecimal totalAmountPayable;
    private BigDecimal amountPaid;
    private BigDecimal pendingAmount;
    private PaymentStatus paymentStatus;
    private String remarks;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Long getPaymentId() { return paymentId; }
    public void setPaymentId(Long paymentId) { this.paymentId = paymentId; }

    public Long getEngineerId() { return engineerId; }
    public void setEngineerId(Long engineerId) { this.engineerId = engineerId; }

    public String getEngineerName() { return engineerName; }
    public void setEngineerName(String engineerName) { this.engineerName = engineerName; }


    public LocalDate getPaymentMonth() { return paymentMonth; }
    public void setPaymentMonth(LocalDate paymentMonth) { this.paymentMonth = paymentMonth; }

    public double getDaysWorked() { return daysWorked; }
    public void setDaysWorked(double daysWorked) { this.daysWorked = daysWorked; }

    public BigDecimal getSalaryPerDay() { return salaryPerDay; }
    public void setSalaryPerDay(BigDecimal salaryPerDay) { this.salaryPerDay = salaryPerDay; }

    public BigDecimal getTotalAmountPayable() { return totalAmountPayable; }
    public void setTotalAmountPayable(BigDecimal totalAmountPayable) { this.totalAmountPayable = totalAmountPayable; }

    public BigDecimal getAmountPaid() { return amountPaid; }
    public void setAmountPaid(BigDecimal amountPaid) { this.amountPaid = amountPaid; }

    public BigDecimal getPendingAmount() { return pendingAmount; }
    public void setPendingAmount(BigDecimal pendingAmount) { this.pendingAmount = pendingAmount; }

    public PaymentStatus getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(PaymentStatus paymentStatus) { this.paymentStatus = paymentStatus; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}