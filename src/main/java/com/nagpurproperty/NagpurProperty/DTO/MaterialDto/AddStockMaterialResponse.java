package com.nagpurproperty.NagpurProperty.DTO.MaterialDto;

import com.nagpurproperty.NagpurProperty.Entity.AddStockMaterial;

import java.time.LocalDate;
import java.time.LocalTime;

public class AddStockMaterialResponse {
    private Long id;
    private String unit;
    private int qty;
    private String billNo;
    private String vehicalNo;
    private LocalDate date;
    private LocalTime time;
    private String remark;
    private String image;

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public String getBillNo() {
        return billNo;
    }

    public void setBillNo(String billNo) {
        this.billNo = billNo;
    }

    public String getVehicalNo() {
        return vehicalNo;
    }

    public void setVehicalNo(String vehicalNo) {
        this.vehicalNo = vehicalNo;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public static AddStockMaterialResponse fromEntity(AddStockMaterial stock) {
        AddStockMaterialResponse dto = new AddStockMaterialResponse();
        dto.setId(stock.getId());
        dto.setUnit(stock.getUnit());
        dto.setQty(stock.getQty());
        dto.setBillNo(stock.getBillNo());
        dto.setVehicalNo(stock.getVehicalNo());
        dto.setDate(stock.getDate());
        dto.setTime(stock.getTime());
        dto.setRemark(stock.getRemark());
        dto.setImage(stock.getImage());
        return dto;
    }
}
