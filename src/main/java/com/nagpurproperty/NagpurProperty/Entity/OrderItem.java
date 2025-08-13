package com.nagpurproperty.NagpurProperty.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.OrderItemStatus;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String materialName;

    private int orderQty;
    private int recivedQty;
    private int reamingQty;
    private double unitCost;

    private double totalCost;
    private OrderItemStatus orderItemStatus=OrderItemStatus.PENDING;
    @ManyToOne
    @JoinColumn(name = "purchase_order_id")
    @JsonIgnore
    private PurchaseOrder purchaseOrder;

    @ManyToOne
    @JoinColumn(name = "stock_transfer_id")
    @JsonIgnore
    private StockTransfer stockTransfer;

    @OneToMany(mappedBy = "orderItem", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<MaterialDeliveryLog> deliveryLogs = new ArrayList<>();


//    @OneToMany(mappedBy = "orderItem", cascade = CascadeType.ALL)
//    private List<SiteStockUsage> siteUsages = new ArrayList<>();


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

    public double getUnitCost() {
        return unitCost;
    }

    public void setUnitCost(double unitCost) {
        this.unitCost = unitCost;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(double totalCost) {
        this.totalCost = totalCost;
    }

    public OrderItemStatus getOrderItemStatus() {
        return orderItemStatus;
    }

    public void setOrderItemStatus(OrderItemStatus orderItemStatus) {
        this.orderItemStatus = orderItemStatus;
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

    public PurchaseOrder getPurchaseOrder() {
        return purchaseOrder;
    }

    public void setPurchaseOrder(PurchaseOrder purchaseOrder) {
        this.purchaseOrder = purchaseOrder;
    }

    public StockTransfer getStockTransfer() {
        return stockTransfer;
    }

    public void setStockTransfer(StockTransfer stockTransfer) {
        this.stockTransfer = stockTransfer;
    }

    public List<MaterialDeliveryLog> getDeliveryLogs() {
        return deliveryLogs;
    }

    public void setDeliveryLogs(List<MaterialDeliveryLog> deliveryLogs) {
        this.deliveryLogs = deliveryLogs;
    }

//    public List<SiteStockUsage> getSiteUsages() {
//        return siteUsages;
//    }
//
//    public void setSiteUsages(List<SiteStockUsage> siteUsages) {
//        this.siteUsages = siteUsages;
//    }
}
