package com.nagpurproperty.NagpurProperty.DTO.MaterialDto;

import com.nagpurproperty.NagpurProperty.DTO.VendorDto.VendorResponse;

import java.time.LocalDate;
import java.time.LocalTime;

public class MaterialResponse {

    private Long id;
    private String siteName;
    private String supplierName;
 //   private String EnginnerName;
    private String materialName;
    private String unit;
    private int qty;
    private String billNo;
    private String vehicalNo;
    private LocalDate date;
    private LocalTime time;
    private String images;
    private String remark;

    private VendorResponse vendor;
//    private SimpleProjectDto project;
    private SimpleEngineerDto addedByEngineer;

    //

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

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

//    public String getEnginnerName() {
//        return EnginnerName;
//    }
//
//    public void setEnginnerName(String enginnerName) {
//        EnginnerName = enginnerName;
//    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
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

    public String getImages() {
        return images;
    }

    public void setImages(String images) {
        this.images = images;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public VendorResponse getVendor() {
        return vendor;
    }

    public void setVendor(VendorResponse vendor) {
        this.vendor = vendor;
    }

    public SimpleEngineerDto getAddedByEngineer() {
        return addedByEngineer;
    }

    public void setAddedByEngineer(SimpleEngineerDto addedByEngineer) {
        this.addedByEngineer = addedByEngineer;
    }
}
