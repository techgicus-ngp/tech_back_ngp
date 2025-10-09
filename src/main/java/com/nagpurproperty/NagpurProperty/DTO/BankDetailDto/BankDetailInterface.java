package com.nagpurproperty.NagpurProperty.DTO.BankDetailDto;

public interface BankDetailInterface {
    Long getBankDetailsId();
    String getBankName();
    String getAccountNumber();
    String getIfscCode();
    String getBranchName();
    Double getCurrentBalance();
    Double getTodayReceiveAmount();
    Double getTodaySendAmount();
    Double getTodayOpeningAmount();
    Double getTodayClosingAmount();
}
