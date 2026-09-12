package com.nagpurproperty.NagpurProperty.DTO.TransactionDto;

import java.time.LocalDate;

public class BankTransactionSummary {
    private LocalDate transactionDate;
    private Double totalCreditAmount;
    private Double totalDebitAmount;
    private Double openingBalance;
    private Double closingBalance;
    private Double creditCashAmount;
    private Double creditCheckAmount;
    private Double creditBankAmount;
    private Double creditDdAmount;
    private Double creditOnlineAmount;
    private Double creditOtherAmount;
    private Double debitCashAmount;
    private Double debitCheckAmount;
    private Double debitBankAmount;
    private Double debitDdAmount;
    private Double debitOnlineAmount;
    private Double debitOtherAmount;
    private Long creditCashCount;
    private Long creditCheckCount;
    private Long creditBankCount;
    private Long creditDdCount;
    private Long creditOnlineCount;
    private Long creditOtherCount;
    private Long debitCashCount;
    private Long debitCheckCount;
    private Long debitBankCount;
    private Long debitDdCount;
    private Long debitOnlineCount;
    private Long debitOtherCount;

    public BankTransactionSummary() {
    }

    public BankTransactionSummary(LocalDate transactionDate, Double totalCreditAmount, Double totalDebitAmount, Double openingBalance, Double closingBalance, Double creditCashAmount, Double creditCheckAmount, Double creditBankAmount, Double creditDdAmount, Double creditOnlineAmount, Double creditOtherAmount, Double debitCashAmount, Double debitCheckAmount, Double debitBankAmount, Double debitDdAmount, Double debitOnlineAmount, Double debitOtherAmount, Long creditCashCount, Long creditCheckCount, Long creditBankCount, Long creditDdCount, Long creditOnlineCount, Long creditOtherCount, Long debitCashCount, Long debitCheckCount, Long debitBankCount, Long debitDdCount, Long debitOnlineCount, Long debitOtherCount) {
        this.transactionDate = transactionDate;
        this.totalCreditAmount = totalCreditAmount;
        this.totalDebitAmount = totalDebitAmount;
        this.openingBalance = openingBalance;
        this.closingBalance = closingBalance;
        this.creditCashAmount = creditCashAmount;
        this.creditCheckAmount = creditCheckAmount;
        this.creditBankAmount = creditBankAmount;
        this.creditDdAmount = creditDdAmount;
        this.creditOnlineAmount = creditOnlineAmount;
        this.creditOtherAmount = creditOtherAmount;
        this.debitCashAmount = debitCashAmount;
        this.debitCheckAmount = debitCheckAmount;
        this.debitBankAmount = debitBankAmount;
        this.debitDdAmount = debitDdAmount;
        this.debitOnlineAmount = debitOnlineAmount;
        this.debitOtherAmount = debitOtherAmount;
        this.creditCashCount = creditCashCount;
        this.creditCheckCount = creditCheckCount;
        this.creditBankCount = creditBankCount;
        this.creditDdCount = creditDdCount;
        this.creditOnlineCount = creditOnlineCount;
        this.creditOtherCount = creditOtherCount;
        this.debitCashCount = debitCashCount;
        this.debitCheckCount = debitCheckCount;
        this.debitBankCount = debitBankCount;
        this.debitDdCount = debitDdCount;
        this.debitOnlineCount = debitOnlineCount;
        this.debitOtherCount = debitOtherCount;
    }

    public LocalDate getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDate transactionDate) {
        this.transactionDate = transactionDate;
    }

    public Double getTotalCreditAmount() {
        return totalCreditAmount;
    }

    public void setTotalCreditAmount(Double totalCreditAmount) {
        this.totalCreditAmount = totalCreditAmount;
    }

    public Double getTotalDebitAmount() {
        return totalDebitAmount;
    }

    public void setTotalDebitAmount(Double totalDebitAmount) {
        this.totalDebitAmount = totalDebitAmount;
    }

    public Double getOpeningBalance() {
        return openingBalance;
    }

    public void setOpeningBalance(Double openingBalance) {
        this.openingBalance = openingBalance;
    }

    public Double getClosingBalance() {
        return closingBalance;
    }

    public void setClosingBalance(Double closingBalance) {
        this.closingBalance = closingBalance;
    }

    public Double getCreditCashAmount() {
        return creditCashAmount;
    }

    public void setCreditCashAmount(Double creditCashAmount) {
        this.creditCashAmount = creditCashAmount;
    }

    public Double getCreditCheckAmount() {
        return creditCheckAmount;
    }

    public void setCreditCheckAmount(Double creditCheckAmount) {
        this.creditCheckAmount = creditCheckAmount;
    }

    public Double getCreditBankAmount() {
        return creditBankAmount;
    }

    public void setCreditBankAmount(Double creditBankAmount) {
        this.creditBankAmount = creditBankAmount;
    }

    public Double getCreditDdAmount() {
        return creditDdAmount;
    }

    public void setCreditDdAmount(Double creditDdAmount) {
        this.creditDdAmount = creditDdAmount;
    }

    public Double getCreditOnlineAmount() {
        return creditOnlineAmount;
    }

    public void setCreditOnlineAmount(Double creditOnlineAmount) {
        this.creditOnlineAmount = creditOnlineAmount;
    }

    public Double getCreditOtherAmount() {
        return creditOtherAmount;
    }

    public void setCreditOtherAmount(Double creditOtherAmount) {
        this.creditOtherAmount = creditOtherAmount;
    }

    public Double getDebitCashAmount() {
        return debitCashAmount;
    }

    public void setDebitCashAmount(Double debitCashAmount) {
        this.debitCashAmount = debitCashAmount;
    }

    public Double getDebitCheckAmount() {
        return debitCheckAmount;
    }

    public void setDebitCheckAmount(Double debitCheckAmount) {
        this.debitCheckAmount = debitCheckAmount;
    }

    public Double getDebitBankAmount() {
        return debitBankAmount;
    }

    public void setDebitBankAmount(Double debitBankAmount) {
        this.debitBankAmount = debitBankAmount;
    }

    public Double getDebitDdAmount() {
        return debitDdAmount;
    }

    public void setDebitDdAmount(Double debitDdAmount) {
        this.debitDdAmount = debitDdAmount;
    }

    public Double getDebitOnlineAmount() {
        return debitOnlineAmount;
    }

    public void setDebitOnlineAmount(Double debitOnlineAmount) {
        this.debitOnlineAmount = debitOnlineAmount;
    }

    public Double getDebitOtherAmount() {
        return debitOtherAmount;
    }

    public void setDebitOtherAmount(Double debitOtherAmount) {
        this.debitOtherAmount = debitOtherAmount;
    }

    public Long getCreditCashCount() {
        return creditCashCount;
    }

    public void setCreditCashCount(Long creditCashCount) {
        this.creditCashCount = creditCashCount;
    }

    public Long getCreditCheckCount() {
        return creditCheckCount;
    }

    public void setCreditCheckCount(Long creditCheckCount) {
        this.creditCheckCount = creditCheckCount;
    }

    public Long getCreditBankCount() {
        return creditBankCount;
    }

    public void setCreditBankCount(Long creditBankCount) {
        this.creditBankCount = creditBankCount;
    }

    public Long getCreditDdCount() {
        return creditDdCount;
    }

    public void setCreditDdCount(Long creditDdCount) {
        this.creditDdCount = creditDdCount;
    }

    public Long getCreditOnlineCount() {
        return creditOnlineCount;
    }

    public void setCreditOnlineCount(Long creditOnlineCount) {
        this.creditOnlineCount = creditOnlineCount;
    }

    public Long getCreditOtherCount() {
        return creditOtherCount;
    }

    public void setCreditOtherCount(Long creditOtherCount) {
        this.creditOtherCount = creditOtherCount;
    }

    public Long getDebitCashCount() {
        return debitCashCount;
    }

    public void setDebitCashCount(Long debitCashCount) {
        this.debitCashCount = debitCashCount;
    }

    public Long getDebitCheckCount() {
        return debitCheckCount;
    }

    public void setDebitCheckCount(Long debitCheckCount) {
        this.debitCheckCount = debitCheckCount;
    }

    public Long getDebitBankCount() {
        return debitBankCount;
    }

    public void setDebitBankCount(Long debitBankCount) {
        this.debitBankCount = debitBankCount;
    }

    public Long getDebitDdCount() {
        return debitDdCount;
    }

    public void setDebitDdCount(Long debitDdCount) {
        this.debitDdCount = debitDdCount;
    }

    public Long getDebitOnlineCount() {
        return debitOnlineCount;
    }

    public void setDebitOnlineCount(Long debitOnlineCount) {
        this.debitOnlineCount = debitOnlineCount;
    }

    public Long getDebitOtherCount() {
        return debitOtherCount;
    }

    public void setDebitOtherCount(Long debitOtherCount) {
        this.debitOtherCount = debitOtherCount;
    }
}
