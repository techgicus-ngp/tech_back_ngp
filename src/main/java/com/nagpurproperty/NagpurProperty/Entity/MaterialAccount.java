package com.nagpurproperty.NagpurProperty.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class MaterialAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long materialAccountId;

    private Double totalAmount = 0.0;
    private Double paidAmount = 0.0;
    private Double balanceAmount = 0.0;

    private String vendorName;


//    @OneToMany(mappedBy = "materialAccount")
//    @JsonIgnore
//    private List<DailyMaterial> dailyMaterials = new ArrayList<>();

    @OneToMany(mappedBy = "materialAccount")
    private List<MaterialPayment> payments = new ArrayList<>();

    public Long getMaterialAccountId() {
        return materialAccountId;
    }

    public void setMaterialAccountId(Long materialAccountId) {
        this.materialAccountId = materialAccountId;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Double getPaidAmount() {
        return paidAmount;
    }

    public void setPaidAmount(Double paidAmount) {
        this.paidAmount = paidAmount;
    }

    public Double getBalanceAmount() {
        return balanceAmount;
    }

    public void setBalanceAmount(Double balanceAmount) {
        this.balanceAmount = balanceAmount;
    }
//
//    public List<DailyMaterial> getDailyMaterials() {
//        return dailyMaterials;
//    }
//
//    public void setDailyMaterials(List<DailyMaterial> dailyMaterials) {
//        this.dailyMaterials = dailyMaterials;
//    }

    public String getVendorName() {
        return vendorName;
    }

    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;
    }

    public List<MaterialPayment> getPayments() {
        return payments;
    }

    public void setPayments(List<MaterialPayment> payments) {
        this.payments = payments;
    }
}
