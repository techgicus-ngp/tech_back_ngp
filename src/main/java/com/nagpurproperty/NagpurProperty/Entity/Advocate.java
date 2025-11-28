package com.nagpurproperty.NagpurProperty.Entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Advocate {

      @Id
      @GeneratedValue(strategy = GenerationType.IDENTITY)
      private Long advocateId;

    @Column(nullable = false)
    private String advocateName;

    @Column(nullable = false,unique = true)
    private String phone;

    private String address;

    private boolean isActive = true;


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
