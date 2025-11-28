package com.nagpurproperty.NagpurProperty.DTO.AdvocateDto;

import jakarta.validation.constraints.NotBlank;

public class AdvocateRequest {

    @NotBlank(message = "Name is required.")
    private String advocateName;

    @NotBlank(message = "Phone no is required.")
    private String phone;

    private String address;


    public String getAdvocateName() {
        return advocateName;
    }

    public void setAdvocateName(String advocateName) {
        this.advocateName = advocateName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
