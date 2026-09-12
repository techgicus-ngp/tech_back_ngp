package com.nagpurproperty.NagpurProperty.DTO.DailyMaterialDto;

import java.util.List;

public class SiteWiseVendorSummaryDTO {

    private String siteName;

    private Double totalAmount;
    private Double paidAmount;
    private Double balanceAmount;

    private List<DailyMaterialResponseDTO> dailyMaterials;

    // getters setters


    public String getSiteName() {
        return siteName;
    }

    public void setSiteName(String siteName) {
        this.siteName = siteName;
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

    public List<DailyMaterialResponseDTO> getDailyMaterials() {
        return dailyMaterials;
    }

    public void setDailyMaterials(List<DailyMaterialResponseDTO> dailyMaterials) {
        this.dailyMaterials = dailyMaterials;
    }
}