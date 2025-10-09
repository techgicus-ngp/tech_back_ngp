package com.nagpurproperty.NagpurProperty.Entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Party {

     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long partyId;

     private String partyName;

     private String phoneNo;

     private String address;

     private String emailId;

     @OneToMany(mappedBy = "party",cascade = CascadeType.ALL)
     List<Transaction> transactions = new ArrayList<>();

    public Party() {
    }

    public Party(Long partyId, String partyName, String phoneNo, String address, String emailId, List<Transaction> transactions) {
        this.partyId = partyId;
        this.partyName = partyName;
        this.phoneNo = phoneNo;
        this.address = address;
        this.emailId = emailId;
        this.transactions = transactions;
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

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    //     private String accountName;
//
//     private String accountHolder;
//
//    private String accountAddress;
//
//     private String gstnNo;
//
//     private String contactNo;
//
//     private String emailId;
//
//     private String bankName;
//
//     private String bankAccount;
//
//     private String accountType;
//
//     private String accountIFSC;
//
//     private String accountBranch;
//
//     @ManyToOne
//     @JoinColumn(name = "company_id")
//     private Company company;
//
//
//     @OneToMany(mappedBy = "party",cascade = CascadeType.ALL,orphanRemoval = true)
//     private List<Transaction> transactions;
//
//    public Party() {
//    }
//
//    public Party(Long partyId, String accountName, String accountHolder, String accountAddress, String gstnNo, String contactNo, String emailId, String bankName, String bankAccount, String accountType, String accountIFSC, String accountBranch, Company company, List<Transaction> transactions) {
//        this.partyId = partyId;
//        this.accountName = accountName;
//        this.accountHolder = accountHolder;
//        this.accountAddress = accountAddress;
//        this.gstnNo = gstnNo;
//        this.contactNo = contactNo;
//        this.emailId = emailId;
//        this.bankName = bankName;
//        this.bankAccount = bankAccount;
//        this.accountType = accountType;
//        this.accountIFSC = accountIFSC;
//        this.accountBranch = accountBranch;
//        this.company = company;
//        this.transactions = transactions;
//    }
//
//    public Long getPartyId() {
//        return partyId;
//    }
//
//    public void setPartyId(Long partyId) {
//        this.partyId = partyId;
//    }
//
//    public String getAccountName() {
//        return accountName;
//    }
//
//    public void setAccountName(String accountName) {
//        this.accountName = accountName;
//    }
//
//    public String getAccountHolder() {
//        return accountHolder;
//    }
//
//    public void setAccountHolder(String accountHolder) {
//        this.accountHolder = accountHolder;
//    }
//
//    public String getAccountAddress() {
//        return accountAddress;
//    }
//
//    public void setAccountAddress(String accountAddress) {
//        this.accountAddress = accountAddress;
//    }
//
//    public String getGstnNo() {
//        return gstnNo;
//    }
//
//    public void setGstnNo(String gstnNo) {
//        this.gstnNo = gstnNo;
//    }
//
//    public String getContactNo() {
//        return contactNo;
//    }
//
//    public void setContactNo(String contactNo) {
//        this.contactNo = contactNo;
//    }
//
//    public String getEmailId() {
//        return emailId;
//    }
//
//    public void setEmailId(String emailId) {
//        this.emailId = emailId;
//    }
//
//    public String getBankName() {
//        return bankName;
//    }
//
//    public void setBankName(String bankName) {
//        this.bankName = bankName;
//    }
//
//    public String getBankAccount() {
//        return bankAccount;
//    }
//
//    public void setBankAccount(String bankAccount) {
//        this.bankAccount = bankAccount;
//    }
//
//    public String getAccountType() {
//        return accountType;
//    }
//
//    public void setAccountType(String accountType) {
//        this.accountType = accountType;
//    }
//
//    public String getAccountIFSC() {
//        return accountIFSC;
//    }
//
//    public void setAccountIFSC(String accountIFSC) {
//        this.accountIFSC = accountIFSC;
//    }
//
//    public String getAccountBranch() {
//        return accountBranch;
//    }
//
//    public void setAccountBranch(String accountBranch) {
//        this.accountBranch = accountBranch;
//    }
//
//    public Company getCompany() {
//        return company;
//    }
//
//    public void setCompany(Company company) {
//        this.company = company;
//    }
//
//    public List<Transaction> getTransactions() {
//        return transactions;
//    }
//
//    public void setTransactions(List<Transaction> transactions) {
//        this.transactions = transactions;
//    }
}