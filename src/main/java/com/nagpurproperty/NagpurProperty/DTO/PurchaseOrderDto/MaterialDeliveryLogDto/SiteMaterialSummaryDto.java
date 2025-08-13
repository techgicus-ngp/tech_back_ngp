package com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.MaterialDeliveryLogDto;

public class SiteMaterialSummaryDto {
    private String siteName;
    private String materialName;
    private int orderQty;
    private int recivedQty;
    private int reamingQty;
    private int usedQty;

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

    public int getOrderQty() {
        return orderQty;
    }

    public void setOrderQty(int orderQty) {
        this.orderQty = orderQty;
    }

    public int getRecivedQty() {
        return recivedQty;
    }

    public void setRecivedQty(int recivedQty) {
        this.recivedQty = recivedQty;
    }

    public int getReamingQty() {
        return reamingQty;
    }

    public void setReamingQty(int reamingQty) {
        this.reamingQty = reamingQty;
    }

    public int getUsedQty() {
        return usedQty;
    }

    public void setUsedQty(int usedQty) {
        this.usedQty = usedQty;
    }
}
