package com.nagpurproperty.NagpurProperty.DTO.EngineerDto.response;

import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.RoleDto;
import com.nagpurproperty.NagpurProperty.DTO.MaterialDto.SimpleEngineerDto;

import java.util.List;

public class EngineerLoginResponse {

    private Long id;
    private String name;
    private String email;
    private String phoneNo;

    private List<SimpleEngineerDto> allowedSite;
    private List<RoleDto> role;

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public List<SimpleEngineerDto> getAllowedSite() {
        return allowedSite;
    }

    public void setAllowedSite(List<SimpleEngineerDto> allowedSite) {
        this.allowedSite = allowedSite;
    }

    public List<RoleDto> getRole() {
        return role;
    }

    public void setRole(List<RoleDto> role) {
        this.role = role;
    }
// Getters and Setters
}
