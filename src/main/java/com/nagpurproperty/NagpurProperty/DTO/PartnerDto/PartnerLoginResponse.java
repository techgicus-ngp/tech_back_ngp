package com.nagpurproperty.NagpurProperty.DTO.PartnerDto;

import com.nagpurproperty.NagpurProperty.DTO.LandDto.LandResponseDto;
import com.nagpurproperty.NagpurProperty.Entity.Role;

import java.util.List;
import java.util.Set;

public class PartnerLoginResponse {

    private List<LandResponseDto> lands;
    private Set<Role> role;

    public PartnerLoginResponse(List<LandResponseDto> lands, Set<com.nagpurproperty.NagpurProperty.Entity.Role> role) {
        this.lands = lands;
        this.role = role;
    }

    public List<LandResponseDto> getLands() {
        return lands;
    }

    public void setLands(List<LandResponseDto> lands) {
        this.lands = lands;
    }

    public Set<com.nagpurproperty.NagpurProperty.Entity.Role> getRole() {
        return role;
    }

    public void setRole(Set<com.nagpurproperty.NagpurProperty.Entity.Role> role) {
        this.role = role;
    }
}
