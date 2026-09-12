package com.nagpurproperty.NagpurProperty.DTO.AdvocateDto;

public class AdvocateResponse {

    private Long advocateId;

    private String advocateName;
    private String phone;
    private String address;
    private boolean isActive;

    public Long getAdvocateId() {
        return advocateId;
    }

    public void setAdvocateId(Long advocateId) {
        this.advocateId = advocateId;
    }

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

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }
}
