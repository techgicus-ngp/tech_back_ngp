package com.nagpurproperty.NagpurProperty.DTO.VendorDto;

import com.nagpurproperty.NagpurProperty.DTO.DailyMaterialDto.DailyMaterialResponseDTO;

import java.util.List;

public class    VendorMaterialResponseDTO {

    private Long vendorId;
    private String vendorName;
    private Double totalAmount;
    private Double paidAmount;
    private Double balanceAmount;

    private List<DailyMaterialResponseDTO> dailyMaterials;

    public Long getVendorId() {
        return vendorId;
    }

    public void setVendorId(Long vendorId) {
        this.vendorId = vendorId;
    }

    public String getVendorName() {
        return vendorName;
    }

    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;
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
