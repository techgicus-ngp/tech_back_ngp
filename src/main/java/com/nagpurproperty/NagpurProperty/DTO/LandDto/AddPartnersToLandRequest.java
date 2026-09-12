package com.nagpurproperty.NagpurProperty.DTO.LandDto;

import java.util.Set;

public class AddPartnersToLandRequest {
    private Set<Long> partnerIds;

    public Set<Long> getPartnerIds() {
        return partnerIds;
    }

    public void setPartnerIds(Set<Long> partnerIds) {
        this.partnerIds = partnerIds;
    }
}
