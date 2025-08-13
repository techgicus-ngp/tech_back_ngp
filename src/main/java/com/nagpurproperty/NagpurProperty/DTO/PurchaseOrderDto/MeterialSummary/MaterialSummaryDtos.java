package com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.MeterialSummary;

import java.util.List;

public class MaterialSummaryDtos {
    private String materialName;
    private String totalOrderQty;
    private List<SiteDistributionDto> siteDistribution;

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }


    public String getTotalOrderQty() {
        return totalOrderQty;
    }

    public void setTotalOrderQty(String totalOrderQty) {
        this.totalOrderQty = totalOrderQty;
    }

    public List<SiteDistributionDto> getSiteDistribution() {
        return siteDistribution;
    }

    public void setSiteDistribution(List<SiteDistributionDto> siteDistribution) {
        this.siteDistribution = siteDistribution;
    }
}


