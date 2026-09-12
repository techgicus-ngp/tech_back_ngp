package com.nagpurproperty.NagpurProperty.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
public class DailyMaterial {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long dailyMaterialId;
    private String siteName;
    private String engineerName;
    private String DmNo;
    private String supplierName;
    private String vehicleNo;
    private LocalDate date;
    private LocalTime time;
    private String  vehicalImg;
    private String remark;
    @OneToMany(mappedBy = "dailyMaterial", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<DailyMaterialitem> materialItems=new ArrayList<>();



    @ManyToOne
    @JoinColumn(name = "vendor_id")
    @JsonBackReference
    private Vendor vendor;

//    @ManyToOne
//    @JoinColumn(name = "material_account_id")
//    @JsonIgnore
//    private MaterialAccount materialAccount;

    public Long getDailyMaterialId() {
        return dailyMaterialId;
    }

    public void setDailyMaterialId(Long dailyMaterialId) {
        this.dailyMaterialId = dailyMaterialId;
    }

    public String getSiteName() {
        return siteName;
    }

    public void setSiteName(String siteName) {
        this.siteName = siteName;
    }

    public String getEngineerName() {
        return engineerName;
    }

    public void setEngineerName(String engineerName) {
        this.engineerName = engineerName;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public String getVehicleNo() {
        return vehicleNo;
    }

    public void setVehicleNo(String vehicleNo) {
        this.vehicleNo = vehicleNo;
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

    public String getVehicalImg() {
        return vehicalImg;
    }

    public void setVehicalImg(String vehicalImg) {
        this.vehicalImg = vehicalImg;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public List<DailyMaterialitem> getMaterialItems() {
        return materialItems;
    }

    public void setMaterialItems(List<DailyMaterialitem> materialItems) {
        this.materialItems = materialItems;
    }

//    public MaterialAccount getMaterialAccount() {
//        return materialAccount;
//    }
//
//    public void setMaterialAccount(MaterialAccount materialAccount) {
//        this.materialAccount = materialAccount;
//    }

    public String getDmNo() {
        return DmNo;
    }

    public void setDmNo(String dmNo) {
        DmNo = dmNo;
    }

    public Vendor getVendor() {
        return vendor;
    }

    public void setVendor(Vendor vendor) {
        this.vendor = vendor;
    }
}