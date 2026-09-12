package com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.OrderItemStatus;

public class PurchaseOrderStatusRequest {
    private OrderItemStatus status;

    public OrderItemStatus getStatus() {
        return status;
    }

    public void setStatus(OrderItemStatus status) {
        this.status = status;
    }
}
