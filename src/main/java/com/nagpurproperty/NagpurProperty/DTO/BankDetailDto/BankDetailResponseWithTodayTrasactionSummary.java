package com.nagpurproperty.NagpurProperty.DTO.BankDetailDto;

public class BankDetailResponseWithTodayTrasactionSummary {

    private Long bankDetailsId;

    private String bankName;

    private String accountNumber;

    private String ifscCode;

    private String branchName;

    private Double currentBalance;

    private Double todayReceiveAmount;

    private Double todaySendAmount;

    private Double todayOpeningAmount;

    private Double todayClosingAmount;

    public BankDetailResponseWithTodayTrasactionSummary() {
    }

    public BankDetailResponseWithTodayTrasactionSummary(Long bankDetailsId, String bankName, String accountNumber, String ifscCode, String branchName, Double currentBalance, Double todayReceiveAmount, Double todaySendAmount, Double todayOpeningAmount, Double todayClosingAmount) {
        this.bankDetailsId = bankDetailsId;
        this.bankName = bankName;
        this.accountNumber = accountNumber;
        this.ifscCode = ifscCode;
        this.branchName = branchName;
        this.currentBalance = currentBalance;
        this.todayReceiveAmount = todayReceiveAmount;
        this.todaySendAmount = todaySendAmount;
        this.todayOpeningAmount = todayOpeningAmount;
        this.todayClosingAmount = todayClosingAmount;
    }

    public Long getBankDetailsId() {
        return bankDetailsId;
    }

    public void setBankDetailsId(Long bankDetailsId) {
        this.bankDetailsId = bankDetailsId;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getIfscCode() {
        return ifscCode;
    }

    public void setIfscCode(String ifscCode) {
        this.ifscCode = ifscCode;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public Double getCurrentBalance() {
        return currentBalance;
    }

    public void setCurrentBalance(Double currentBalance) {
        this.currentBalance = currentBalance;
    }

    public Double getTodayReceiveAmount() {
        return todayReceiveAmount;
    }

    public void setTodayReceiveAmount(Double todayReceiveAmount) {
        this.todayReceiveAmount = todayReceiveAmount;
    }

    public Double getTodaySendAmount() {
        return todaySendAmount;
    }

    public void setTodaySendAmount(Double todaySendAmount) {
        this.todaySendAmount = todaySendAmount;
    }

    public Double getTodayOpeningAmount() {
        return todayOpeningAmount;
    }

    public void setTodayOpeningAmount(Double todayOpeningAmount) {
        this.todayOpeningAmount = todayOpeningAmount;
    }

    public Double getTodayClosingAmount() {
        return todayClosingAmount;
    }

    public void setTodayClosingAmount(Double todayClosingAmount) {
        this.todayClosingAmount = todayClosingAmount;
    }
}
