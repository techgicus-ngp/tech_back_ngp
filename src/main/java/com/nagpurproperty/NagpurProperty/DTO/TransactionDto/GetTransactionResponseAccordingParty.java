package com.nagpurproperty.NagpurProperty.DTO.TransactionDto;

import java.util.List;

public class GetTransactionResponseAccordingParty {
    private List<TransactionResponse> payments;
    private List<TransactionResponse> receipts;


    public GetTransactionResponseAccordingParty() {
    }

    public GetTransactionResponseAccordingParty(List<TransactionResponse> payments, List<TransactionResponse> receipts) {
        this.payments = payments;
        this.receipts = receipts;
    }

    public List<TransactionResponse> getPayments() {
        return payments;
    }

    public void setPayments(List<TransactionResponse> payments) {
        this.payments = payments;
    }

    public List<TransactionResponse> getReceipts() {
        return receipts;
    }

    public void setReceipts(List<TransactionResponse> receipts) {
        this.receipts = receipts;
    }
}