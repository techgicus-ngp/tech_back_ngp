package com.nagpurproperty.NagpurProperty.Entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;


@Entity
public class BankDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bankDetailsId;

    private String bankName;

    private String accountNumber;

    private String ifscCode;

    private String branchName;

    private Double currentBalance;

    @OneToMany(mappedBy = "bankDetails",cascade = CascadeType.ALL)
    private List<Transaction> transactions = new ArrayList<>();

    public BankDetails() {
    }

    public BankDetails(Long bankDetailsId, String bankName, String accountNumber, String ifscCode, String branchName, Double currentBalance, List<Transaction> transactions) {
        this.bankDetailsId = bankDetailsId;
        this.bankName = bankName;
        this.accountNumber = accountNumber;
        this.ifscCode = ifscCode;
        this.branchName = branchName;
        this.currentBalance = currentBalance;
        this.transactions = transactions;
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

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
    }
}
