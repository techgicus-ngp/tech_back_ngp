package com.nagpurproperty.NagpurProperty.DTO.PartnerDto;


import com.nagpurproperty.NagpurProperty.DTO.LandDto.LandTransactions.LandTransactionDto;

import java.util.List;

public class PartnerRequestDto {
    private Long id;
    private String name;
    private String city;
    private String phoneNumber;
    private String addhar_number;

    private List<LandTransactionDto> landTransactions;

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

    public String getAddhar_number() {
        return addhar_number;
    }

    public void setAddhar_number(String addhar_number) {
        this.addhar_number = addhar_number;
    }

    public List<LandTransactionDto> getLandTransactions() {
        return landTransactions;
    }

    public void setLandTransactions(List<LandTransactionDto> landTransactions) {
        this.landTransactions = landTransactions;
    }
}
