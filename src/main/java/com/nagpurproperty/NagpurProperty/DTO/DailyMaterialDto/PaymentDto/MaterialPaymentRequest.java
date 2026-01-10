package com.nagpurproperty.NagpurProperty.DTO.DailyMaterialDto.PaymentDto;

public class MaterialPaymentRequest {

    private String vendorName;
    private Double amount;
    private String paymentMode;
    private String remark;

    public String getVendorName() {
        return vendorName;
    }

    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;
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
    //    private Long materialAccountId;
//    private Double paymentAmount;
//    private String paymentMode;
//    private String remark;
//
//    public Long getMaterialAccountId() {
//        return materialAccountId;
//    }
//
//    public void setMaterialAccountId(Long materialAccountId) {
//        this.materialAccountId = materialAccountId;
//    }
//
//    public Double getPaymentAmount() {
//        return paymentAmount;
//    }
//
//    public void setPaymentAmount(Double paymentAmount) {
//        this.paymentAmount = paymentAmount;
//    }
//
//    public String getPaymentMode() {
//        return paymentMode;
//    }
//
//    public void setPaymentMode(String paymentMode) {
//        this.paymentMode = paymentMode;
//    }
//
//    public String getRemark() {
//        return remark;
//    }
//
//    public void setRemark(String remark) {
//        this.remark = remark;
//    }
}
