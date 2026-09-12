package com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.MeterialSummary;

public class MaterialQtySummaryDto {
    private String materialName;
    //  private int totalReceivedQty;
    private int remainingQty;

    public MaterialQtySummaryDto(String materialName, int remainingQty) {
        this.materialName = materialName;
        this.remainingQty = remainingQty;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public int getRemainingQty() {
        return remainingQty;
    }

    public void setRemainingQty(int remainingQty) {
        this.remainingQty = remainingQty;
    }
}