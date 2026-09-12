package com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.StockUsedDto;

import java.util.Map;

public class StockUsageSummaryDto {
    private String materialName;
    private int receivedQty;
    private int totalUsed;
    private int remainingQty;
    private Map<String, Integer> usedBySite;
    
    // Getters and Setters


    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public int getReceivedQty() {
        return receivedQty;
    }

    public void setReceivedQty(int receivedQty) {
        this.receivedQty = receivedQty;
    }

    public int getTotalUsed() {
        return totalUsed;
    }

    public void setTotalUsed(int totalUsed) {
        this.totalUsed = totalUsed;
    }

    public int getRemainingQty() {
        return remainingQty;
    }

    public void setRemainingQty(int remainingQty) {
        this.remainingQty = remainingQty;
    }

    public Map<String, Integer> getUsedBySite() {
        return usedBySite;
    }

    public void setUsedBySite(Map<String, Integer> usedBySite) {
        this.usedBySite = usedBySite;
    }
}
