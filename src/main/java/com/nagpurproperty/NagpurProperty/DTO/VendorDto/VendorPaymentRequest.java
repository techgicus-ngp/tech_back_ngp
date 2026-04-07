package com.nagpurproperty.NagpurProperty.DTO.VendorDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.InstallmentStatus;

import java.time.LocalDate;

public class VendorPaymentRequest {
    private Long vendorId;
    private Double amount;
    private String paymentMode;
    private String remark;
    private String siteName;

    public Long getVendorId() {
        return vendorId;
    }

    public void setVendorId(Long vendorId) {
        this.vendorId = vendorId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getSiteName() {
        return siteName;
    }

    public void setSiteName(String siteName) {
        this.siteName = siteName;
    }
}
