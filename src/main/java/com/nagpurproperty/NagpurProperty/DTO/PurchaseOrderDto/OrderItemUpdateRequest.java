package com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto;

public class OrderItemUpdateRequest {
    private String materialName;
    private Integer orderQty;
    private Double unitCost;
    // getters & setters


    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public Integer getOrderQty() {
        return orderQty;
    }

    public void setOrderQty(Integer orderQty) {
        this.orderQty = orderQty;
    }

    public Double getUnitCost() {
        return unitCost;
    }

    public void setUnitCost(Double unitCost) {
        this.unitCost = unitCost;
    }
}
