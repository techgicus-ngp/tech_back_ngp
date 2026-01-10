package com.nagpurproperty.NagpurProperty.DTO.DailyMaterialDto.PaymentDto;

public class MaterialPaymentResponse {

    private Long materialAccountId;
    private Double totalAmount;
    private Double paidAmount;
    private Double balanceAmount;

    public Long getMaterialAccountId() {
        return materialAccountId;
    }

    public void setMaterialAccountId(Long materialAccountId) {
        this.materialAccountId = materialAccountId;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Double getPaidAmount() {
        return paidAmount;
    }

    public void setPaidAmount(Double paidAmount) {
        this.paidAmount = paidAmount;
    }

    public Double getBalanceAmount() {
        return balanceAmount;
    }

    public void setBalanceAmount(Double balanceAmount) {
        this.balanceAmount = balanceAmount;
    }
}
