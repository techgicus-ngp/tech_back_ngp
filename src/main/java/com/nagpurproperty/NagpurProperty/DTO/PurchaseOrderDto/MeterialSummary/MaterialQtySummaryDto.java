package com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.MeterialSummary;

public class MaterialQtySummaryDto {
    private String materialName;
    private int totalReceivedQty;

    public MaterialQtySummaryDto(String materialName, int totalReceivedQty) {
        this.materialName = materialName;
        this.totalReceivedQty = totalReceivedQty;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public int getTotalReceivedQty() {
        return totalReceivedQty;
    }

    public void setTotalReceivedQty(int totalReceivedQty) {
        this.totalReceivedQty = totalReceivedQty;
    }
}
