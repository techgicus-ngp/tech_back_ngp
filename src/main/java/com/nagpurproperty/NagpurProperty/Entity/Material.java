//package com.nagpurproperty.NagpurProperty.Entity;
//
//import com.fasterxml.jackson.annotation.JsonIgnore;
//import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
//import jakarta.persistence.*;
//
//import java.time.LocalDate;
//import java.time.LocalTime;
//import java.util.ArrayList;
//import java.util.List;
//
//@Entity
//public class Material {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//    private String siteName;
//    private String supplierName;
//    private String EnginnerName;
//    private String materialName;
//    private String unit;
//    private int qty;
//    private String billNo;
//    private String vehicalNo;
//    private LocalDate date;
//    private LocalTime time;
//    private String images;
//    private String remark;
//
//    @ManyToOne
//    @JoinColumn(name = "vendor_id")
//    private Vendor vendor;
//
//    @ManyToOne
//    @JoinColumn(name = "engineer_id")
//    @JsonIgnoreProperties("materials")
//    private Engineer addedByEngineer;
//
//    @ManyToOne
//    @JoinColumn(name = "project_id")
//    @JsonIgnoreProperties("materials")
//    private Project project;
//    @OneToMany(mappedBy = "material", cascade = CascadeType.ALL)
//    @JsonIgnoreProperties("material")
//    private List<AddStockMaterial> stockAdditions = new ArrayList<>();
//
//    @OneToMany(mappedBy = "material", cascade = CascadeType.ALL)
//    private List<StockUsage> stockUsages = new ArrayList<>();
//
//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public String getSiteName() {
//        return siteName;
//    }
//
//    public void setSiteName(String siteName) {
//        this.siteName = siteName;
//    }
//
//    public String getSupplierName() {
//        return supplierName;
//    }
//
//    public void setSupplierName(String supplierName) {
//        this.supplierName = supplierName;
//    }
//
//    public String getEnginnerName() {
//        return EnginnerName;
//    }
//
//    public void setEnginnerName(String enginnerName) {
//        EnginnerName = enginnerName;
//    }
//
//    public String getMaterialName() {
//        return materialName;
//    }
//
//    public void setMaterialName(String materialName) {
//        this.materialName = materialName;
//    }
//
//    public String getUnit() {
//        return unit;
//    }
//
//    public void setUnit(String unit) {
//        this.unit = unit;
//    }
//
//    public int getQty() {
//        return qty;
//    }
//
//    public void setQty(int qty) {
//        this.qty = qty;
//    }
//
//    public String getBillNo() {
//        return billNo;
//    }
//
//    public void setBillNo(String billNo) {
//        this.billNo = billNo;
//    }
//
//    public String getVehicalNo() {
//        return vehicalNo;
//    }
//
//    public void setVehicalNo(String vehicalNo) {
//        this.vehicalNo = vehicalNo;
//    }
//
//    public LocalDate getDate() {
//        return date;
//    }
//
//    public void setDate(LocalDate date) {
//        this.date = date;
//    }
//
//    public LocalTime getTime() {
//        return time;
//    }
//
//    public void setTime(LocalTime time) {
//        this.time = time;
//    }
//
//    public String getImages() {
//        return images;
//    }
//
//    public void setImages(String images) {
//        this.images = images;
//    }
//
//    public String getRemark() {
//        return remark;
//    }
//
//    public void setRemark(String remark) {
//        this.remark = remark;
//    }
//
//    public Vendor getVendor() {
//        return vendor;
//    }
//
//    public void setVendor(Vendor vendor) {
//        this.vendor = vendor;
//    }
//
//    public Engineer getAddedByEngineer() {
//        return addedByEngineer;
//    }
//
//    public void setAddedByEngineer(Engineer addedByEngineer) {
//        this.addedByEngineer = addedByEngineer;
//    }
//
//    public Project getProject() {
//        return project;
//    }
//
//    public void setProject(Project project) {
//        this.project = project;
//    }
//
//
//    public List<AddStockMaterial> getStockAdditions() {
//        return stockAdditions;
//    }
//
//    public void setStockAdditions(List<AddStockMaterial> stockAdditions) {
//        this.stockAdditions = stockAdditions;
//    }
//
//    public List<StockUsage> getStockUsages() {
//        return stockUsages;
//    }
//
//    public void setStockUsages(List<StockUsage> stockUsages) {
//        this.stockUsages = stockUsages;
//    }
//}
