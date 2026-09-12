package com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.StockTransferDto;

import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.OrderItemRequest;

import java.time.LocalDate;
import java.util.List;

public class StockTransferRequest {
    private Long id;
    private String materialName;
    private String fromsite;
    private String tosite;
    private int transferQty;
    private String note;
//    private List<OrderItemRequest> orderItems;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFromsite() {
        return fromsite;
    }

    public void setFromsite(String fromsite) {
        this.fromsite = fromsite;
    }

    public String getTosite() {
        return tosite;
    }

    public void setTosite(String tosite) {
        this.tosite = tosite;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public int getTransferQty() {
        return transferQty;
    }

    public void setTransferQty(int transferQty) {
        this.transferQty = transferQty;
    }

//    public List<OrderItemRequest> getOrderItems() {
//        return orderItems;
//    }
//
//    public void setOrderItems(List<OrderItemRequest> orderItems) {
//        this.orderItems = orderItems;
//    }
}
