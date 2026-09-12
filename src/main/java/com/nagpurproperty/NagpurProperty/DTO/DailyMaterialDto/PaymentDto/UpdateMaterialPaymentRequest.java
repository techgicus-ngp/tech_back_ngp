package com.nagpurproperty.NagpurProperty.DTO.DailyMaterialDto.PaymentDto;

public class UpdateMaterialPaymentRequest {

    private Double amount;
    private String paymentMode;
    private String remark;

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
}
