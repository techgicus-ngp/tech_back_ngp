package com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto;

public class MaterialTransferRequest {
    private String materialName;
    private String fromSite;
    private String toSite;
    private int transferQty;

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public String getFromSite() {
        return fromSite;
    }

    public void setFromSite(String fromSite) {
        this.fromSite = fromSite;
    }

    public String getToSite() {
        return toSite;
    }

    public void setToSite(String toSite) {
        this.toSite = toSite;
    }

    public int getTransferQty() {
        return transferQty;
    }

    public void setTransferQty(int transferQty) {
        this.transferQty = transferQty;
    }
}
