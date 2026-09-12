package com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.StockUsedDto;

public class SiteMaterialUsageSummaryDto {
    private String siteName;
    private String materialName;
    private String usedFor;
    private int totalUsedQty;

    // Constructor

    public SiteMaterialUsageSummaryDto(String siteName, String materialName, String usedFor, int totalUsedQty) {
        this.siteName = siteName;
        this.materialName = materialName;
        this.usedFor = usedFor;
        this.totalUsedQty = totalUsedQty;
    }

    public String getSiteName() {
        return siteName;
    }

    public void setSiteName(String siteName) {
        this.siteName = siteName;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public String getUsedFor() {
        return usedFor;
    }

    public void setUsedFor(String usedFor) {
        this.usedFor = usedFor;
    }

    public int getTotalUsedQty() {
        return totalUsedQty;
    }

    public void setTotalUsedQty(int totalUsedQty) {
        this.totalUsedQty = totalUsedQty;
    }


    // Getters & setters (or use Lombok @Data if preferred)
}
