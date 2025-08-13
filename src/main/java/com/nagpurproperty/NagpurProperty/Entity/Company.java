package com.nagpurproperty.NagpurProperty.Entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Company {

     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long companyId;

     private String companyName;

     private String address;

     private String phoneNumber;

     private String emailId;

     @OneToMany(mappedBy = "company",cascade = CascadeType.ALL,orphanRemoval = true)
     private List<Party> parties;

    public Company() {
    }

    public Company(Long companyId, String companyName, String address, String phoneNumber, String emailId, List<Party> parties) {
        this.companyId = companyId;
        this.companyName = companyName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.emailId = emailId;
        this.parties = parties;
    }

    public Long getCompanyId() {
        return companyId;
    }

    public void setCompanyId(Long companyId) {
        this.companyId = companyId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public List<Party> getParties() {
        return parties;
    }

    public void setParties(List<Party> parties) {
        this.parties = parties;
    }
}