package com.nagpurproperty.NagpurProperty.DTO.CompanyDto;

public class CompanyResponse {
    private Long companyId;

    private String companyName;

    private String address;

    private String phoneNumber;

    private String emailId;

    public CompanyResponse() {
    }

    public CompanyResponse(Long companyId, String companyName, String address, String phoneNumber, String emailId) {
        this.companyId = companyId;
        this.companyName = companyName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.emailId = emailId;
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
}