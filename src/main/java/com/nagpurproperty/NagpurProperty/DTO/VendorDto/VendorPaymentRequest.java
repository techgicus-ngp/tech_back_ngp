package com.nagpurproperty.NagpurProperty.DTO.VendorDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.InstallmentStatus;

import java.time.LocalDate;

public class VendorPaymentRequest {
    private Double amount;
    private InstallmentStatus paymentMode;
    private LocalDate paymentDate;
    private String remark;
    private Long projectId;
    private Long vendorId;

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public InstallmentStatus getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(InstallmentStatus paymentMode) {
        this.paymentMode = paymentMode;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public Long getVendorId() {
        return vendorId;
    }

    public void setVendorId(Long vendorId) {
        this.vendorId = vendorId;
    }
}
