package com.nagpurproperty.NagpurProperty.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
public class DailyMaterialitem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long dailyMaterialItemId;

    private String dailyMaterialName;
    private String unit;
    private int  materialQty;
    private Double price;

    @ManyToOne
    @JoinColumn(name = "daily_material_id")
    @JsonBackReference
    private DailyMaterial dailyMaterial;

    public Long getDailyMaterialItemId() {
        return dailyMaterialItemId;
    }

    public void setDailyMaterialItemId(Long dailyMaterialItemId) {
        this.dailyMaterialItemId = dailyMaterialItemId;
    }

    public String getDailyMaterialName() {
        return dailyMaterialName;
    }

    public void setDailyMaterialName(String dailyMaterialName) {
        this.dailyMaterialName = dailyMaterialName;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public int getMaterialQty() {
        return materialQty;
    }

    public void setMaterialQty(int materialQty) {
        this.materialQty = materialQty;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public DailyMaterial getDailyMaterial() {
        return dailyMaterial;
    }

    public void setDailyMaterial(DailyMaterial dailyMaterial) {
        this.dailyMaterial = dailyMaterial;
    }
}