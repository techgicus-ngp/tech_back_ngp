package com.nagpurproperty.NagpurProperty.DTO.PurchaserDto;

import com.nagpurproperty.NagpurProperty.DTO.LandDto.LandTransactions.LandTransactionDto;
import jakarta.persistence.Column;

import java.util.List;

public class PurchaserRequestDto {
    private Long id;
    private String name;
    private String phoneNumber;
    private String address;
    private String aadharNumber;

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

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAadharNumber() {
        return aadharNumber;
    }

    public void setAadharNumber(String aadharNumber) {
        this.aadharNumber = aadharNumber;
    }


}
