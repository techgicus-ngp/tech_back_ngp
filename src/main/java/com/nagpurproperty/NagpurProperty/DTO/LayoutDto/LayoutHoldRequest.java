package com.nagpurproperty.NagpurProperty.DTO.LayoutDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.LayoutStatus;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.PlotFacing;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.PlotType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

public class LayoutHoldRequest {
    private Long id;
    @Enumerated(EnumType.STRING)
    private LayoutStatus layoutStatus ;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LayoutStatus getLayoutStatus() {
        return layoutStatus;
    }

    public void setLayoutStatus(LayoutStatus layoutStatus) {
        this.layoutStatus = layoutStatus;
    }
}
