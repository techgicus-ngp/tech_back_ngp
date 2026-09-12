package com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto;

public class OrderItemDto {
    private Long id;
    private String materialName;
    private int orderQty;
    private int recivedQty;
    private int reamingQty;
    private Double unitCost;
    private Double totalCost;
    private String orderItemStatus;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Double getUnitCost() {
        return unitCost;
    }

    public void setUnitCost(Double unitCost) {
        this.unitCost = unitCost;
    }

    public Double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(Double totalCost) {
        this.totalCost = totalCost;
    }

    public String getOrderItemStatus() {
        return orderItemStatus;
    }

    public void setOrderItemStatus(String orderItemStatus) {
        this.orderItemStatus = orderItemStatus;
    }
}
