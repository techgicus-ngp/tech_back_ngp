package com.nagpurproperty.NagpurProperty.DTO.TransactionDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.TransactionMode;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TransactionType;

import java.time.LocalDate;

public class TransactionResponseWithPartyDetails {
    private Long transactionId;

    private Double amount;

    private TransactionType transactionType;

    private TransactionMode transactionMode;

    private LocalDate transactionDate;

    private String checkNo;

    private String onlineTransactionId;

    private String remark;

    private String documentUrl;

    private Long partyId;

    private String partyName;

    private String phoneNo;

    private String address;

    private String emailId;

    public TransactionResponseWithPartyDetails() {
    }

    public TransactionResponseWithPartyDetails(Long transactionId, Double amount, TransactionType transactionType, TransactionMode transactionMode, LocalDate transactionDate, String checkNo, String onlineTransactionId, String remark, String documentUrl, Long partyId, String partyName, String phoneNo, String address, String emailId) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.transactionType = transactionType;
        this.transactionMode = transactionMode;
        this.transactionDate = transactionDate;
        this.checkNo = checkNo;
        this.onlineTransactionId = onlineTransactionId;
        this.remark = remark;
        this.documentUrl = documentUrl;
        this.partyId = partyId;
        this.partyName = partyName;
        this.phoneNo = phoneNo;
        this.address = address;
        this.emailId = emailId;
    }

    public Long getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(Long transactionId) {
        this.transactionId = transactionId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }

    public TransactionMode getTransactionMode() {
        return transactionMode;
    }

    public void setTransactionMode(TransactionMode transactionMode) {
        this.transactionMode = transactionMode;
    }

    public LocalDate getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDate transactionDate) {
        this.transactionDate = transactionDate;
    }

    public String getCheckNo() {
        return checkNo;
    }

    public void setCheckNo(String checkNo) {
        this.checkNo = checkNo;
    }

    public String getOnlineTransactionId() {
        return onlineTransactionId;
    }

    public void setOnlineTransactionId(String onlineTransactionId) {
        this.onlineTransactionId = onlineTransactionId;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getDocumentUrl() {
        return documentUrl;
    }

    public void setDocumentUrl(String documentUrl) {
        this.documentUrl = documentUrl;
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

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }
}
