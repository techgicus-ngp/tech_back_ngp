package com.nagpurproperty.NagpurProperty.DTO.HeadDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.Gender;

public class HeadResponse {

    private Long headId;

    private String name;

    private String emailId;

    private String password;

    private Gender gender;

    private String phoneNumber;

    public HeadResponse() {
    }

    public HeadResponse(Long headId, String name, String emailId, String password, Gender gender, String phoneNumber) {
        this.headId = headId;
        this.name = name;
        this.emailId = emailId;
        this.password = password;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
    }

    public Long getHeadId() {
        return headId;
    }

    public void setHeadId(Long headId) {
        this.headId = headId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}