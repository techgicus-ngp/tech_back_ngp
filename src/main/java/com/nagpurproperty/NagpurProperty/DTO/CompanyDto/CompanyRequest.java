package com.nagpurproperty.NagpurProperty.DTO.CompanyDto;

public class CompanyRequest {
    private String companyName;

    private String address;

    private String phoneNumber;

    private String emailId;

    public CompanyRequest() {
    }

    public CompanyRequest(String companyName, String address, String phoneNumber, String emailId) {
        this.companyName = companyName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.emailId = emailId;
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
}