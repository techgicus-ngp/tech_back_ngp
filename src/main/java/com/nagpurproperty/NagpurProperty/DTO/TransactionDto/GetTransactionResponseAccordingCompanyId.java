package com.nagpurproperty.NagpurProperty.DTO.TransactionDto;

import java.math.BigDecimal;

public class GetTransactionResponseAccordingCompanyId {
    private Long partyId;
    private String partyName;
    private BigDecimal totalPaymentAmount;
    private BigDecimal totalReceiptAmount;


    public GetTransactionResponseAccordingCompanyId() {
    }

    public GetTransactionResponseAccordingCompanyId(Long partyId, String partyName, BigDecimal totalPaymentAmount, BigDecimal totalReceiptAmount) {
        this.partyId = partyId;
        this.partyName = partyName;
        this.totalPaymentAmount = totalPaymentAmount;
        this.totalReceiptAmount = totalReceiptAmount;
    }


    public Long getPartyId() {
        return partyId;
    }

    public void setPartyId(Long partyId) {
        this.partyId = partyId;
    }

    public String getPartyName() {
        return partyName;
    }

    public void setPartyName(String partyName) {
        this.partyName = partyName;
    }

    public BigDecimal getTotalPaymentAmount() {
        return totalPaymentAmount;
    }

    public void setTotalPaymentAmount(BigDecimal totalPaymentAmount) {
        this.totalPaymentAmount = totalPaymentAmount;
    }

    public BigDecimal getTotalReceiptAmount() {
        return totalReceiptAmount;
    }

    public void setTotalReceiptAmount(BigDecimal totalReceiptAmount) {
        this.totalReceiptAmount = totalReceiptAmount;
    }
}