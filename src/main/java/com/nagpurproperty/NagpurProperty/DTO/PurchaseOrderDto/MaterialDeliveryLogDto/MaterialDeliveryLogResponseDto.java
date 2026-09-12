package com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.MaterialDeliveryLogDto;

import java.time.LocalDate;
import java.time.LocalTime;

public class MaterialDeliveryLogResponseDto {
    private Long id;
    private int deliveredQty;
    private LocalDate deliveredDate;
    private LocalTime deliveredTime;
    private String vehicleNo;
    private String materialName;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getDeliveredQty() {
        return deliveredQty;
    }

    public void setDeliveredQty(int deliveredQty) {
        this.deliveredQty = deliveredQty;
    }

    public LocalDate getDeliveredDate() {
        return deliveredDate;
    }

    public void setDeliveredDate(LocalDate deliveredDate) {
        this.deliveredDate = deliveredDate;
    }

    public LocalTime getDeliveredTime() {
        return deliveredTime;
    }

    public void setDeliveredTime(LocalTime deliveredTime) {
        this.deliveredTime = deliveredTime;
    }

    public String getVehicleNo() {
        return vehicleNo;
    }

    public void setVehicleNo(String vehicleNo) {
        this.vehicleNo = vehicleNo;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }
}
