package com.nagpurproperty.NagpurProperty.DTO.MaterialDto;

import java.util.List;

public class UseStockResponse {
    private Long materialId;
    private String materialName;
    private int totalQuantity;
    private List<UseStockRequest> stockUsages;


    public Long getMaterialId() {
        return materialId;
    }

    public void setMaterialId(Long materialId) {
        this.materialId = materialId;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public int getTotalQuantity() {
        return totalQuantity;
    }

    public void setTotalQuantity(int totalQuantity) {
        this.totalQuantity = totalQuantity;
    }

    public List<UseStockRequest> getStockUsages() {
        return stockUsages;
    }

    public void setStockUsages(List<UseStockRequest> stockUsages) {
        this.stockUsages = stockUsages;
    }
}
