package com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.MeterialSummary;

public class SiteDistributionDto {
    private String siteName;
    private String quantity;


    public SiteDistributionDto(String siteName, String quantity) {
        this.siteName = siteName;
        this.quantity = quantity;
    }

    public String getSiteName() {
        return siteName;
    }

    public void setSiteName(String siteName) {
        this.siteName = siteName;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }
}