//package com.nagpurproperty.NagpurProperty.Entity;
//
//import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
//import jakarta.persistence.*;
//
//import java.time.LocalDate;
//import java.time.LocalTime;
//
//@Entity
//public class StockUsage {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//    private String unit;
//    private int qty;
//    private String remark;
////
////    @ManyToOne
////    @JoinColumn(name = "material_id")
////    private Material material;
//
//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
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
//    public String getRemark() {
//        return remark;
//    }
//
//    public void setRemark(String remark) {
//        this.remark = remark;
//    }
////
////    public Material getMaterial() {
////        return material;
////    }
////
////    public void setMaterial(Material material) {
////        this.material = material;
////    }
//}