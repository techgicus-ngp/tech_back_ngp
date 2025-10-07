package com.nagpurproperty.NagpurProperty.DTO.TransactionDto;

import java.time.LocalDate;

public interface BankTransactionSummaryInterface {
    LocalDate getTransactionDate();
    Double getTotalCreditAmount();
    Double getTotalDebitAmount();

    Double getOpeningBalance();
    Double getClosingBalance();

    Double getCreditCashAmount();
    Double getCreditCheckAmount();
    Double getCreditBankAmount();
    Double getCreditDdAmount();
    Double getCreditOnlineAmount();
    Double getCreditOtherAmount();

    Double getDebitCashAmount();
    Double getDebitCheckAmount();
    Double getDebitBankAmount();
    Double getDebitDdAmount();
    Double getDebitOnlineAmount();
    Double getDebitOtherAmount();

    Long getCreditCashCount();
    Long getCreditCheckCount();
    Long getCreditBankCount();
    Long getCreditDdCount();
    Long getCreditOnlineCount();
    Long getCreditOtherCount();

    Long getDebitCashCount();
    Long getDebitCheckCount();
    Long getDebitBankCount();
    Long getDebitDdCount();
    Long getDebitOnlineCount();
    Long getDebitOtherCount();
}
