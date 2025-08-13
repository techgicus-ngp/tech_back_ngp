package com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto;

import java.util.List;

public class PurchaseOrderHistoryDto {
    private Long id;
    private String siteName;
    private List<OrderItemDto> orderItems;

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

    public List<OrderItemDto> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderItemDto> orderItems) {
        this.orderItems = orderItems;
    }
}
