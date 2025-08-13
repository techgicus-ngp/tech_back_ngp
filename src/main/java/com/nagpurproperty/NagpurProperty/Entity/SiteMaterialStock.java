package com.nagpurproperty.NagpurProperty.Entity;

import jakarta.persistence.*;

@Entity
public class SiteMaterialStock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String siteName;
    private String materialName;

    private int totalOrderQuantity;  // total order qty

    private int orderReceivedQty;          // from OrderItem deliveries
    private int transferReceivedQty;   // from StockTransfer.tosite
    private int totalReceivedQty;      // calculated = receivedQty + transferReceivedQty

    private int usedQty;
    private int remainingQty;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public int getOrderReceivedQty() {
        return orderReceivedQty;
    }

    public void setOrderReceivedQty(int orderReceivedQty) {
        this.orderReceivedQty = orderReceivedQty;
    }

    public int getTransferReceivedQty() {
        return transferReceivedQty;
    }

    public void setTransferReceivedQty(int transferReceivedQty) {
        this.transferReceivedQty = transferReceivedQty;
    }

    public int getTotalReceivedQty() {
        return totalReceivedQty;
    }

    public void setTotalReceivedQty(int totalReceivedQty) {
        this.totalReceivedQty = totalReceivedQty;
    }

    public int getUsedQty() {
        return usedQty;
    }

    public void setUsedQty(int usedQty) {
        this.usedQty = usedQty;
    }

    public int getRemainingQty() {
        return remainingQty;
    }

    public void setRemainingQty(int remainingQty) {
        this.remainingQty = remainingQty;
    }

    public int getTotalOrderQuantity() {
        return totalOrderQuantity;
    }

    public void setTotalOrderQuantity(int totalOrderQuantity) {
        this.totalOrderQuantity = totalOrderQuantity;
    }
}

