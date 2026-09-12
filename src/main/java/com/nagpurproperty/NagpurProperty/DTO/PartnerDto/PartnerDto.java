package com.nagpurproperty.NagpurProperty.DTO.PartnerDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.PartnerStatus;

public class PartnerDto {

    private Long id;
    private String name;
    private String city;
    private String phoneNumber;
    private String addharNumber;
    private String email;
    private String password;
    private PartnerStatus partnerStatus;

//    public PartnerDto(Long id, String name, String city, String phoneNumber, String addharNumber, String email) {
//        this.id = id;
//        this.name = name;
//        this.city = city;
//        this.phoneNumber = phoneNumber;
//        this.addharNumber = addharNumber;
//        this.email = email;
//
//    }


    public PartnerDto(Long id, String name, String city, String phoneNumber, String addharNumber, String email, PartnerStatus partnerStatus) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.phoneNumber = phoneNumber;
        this.addharNumber = addharNumber;
        this.email = email;

        this.partnerStatus = partnerStatus;
    }

    public PartnerDto() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddharNumber() {
        return addharNumber;
    }

    public void setAddharNumber(String addharNumber) {
        this.addharNumber = addharNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public PartnerStatus getPartnerStatus() {
        return partnerStatus;
    }

    public void setPartnerStatus(PartnerStatus partnerStatus) {
        this.partnerStatus = partnerStatus;
    }
}
