package com.nagpurproperty.NagpurProperty.DTO.DailyMaterialDto;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class DailyMaterialResponseDTO {
    private Long dailyMaterialId;
    private String siteName;
    private String engineerName;
    private String supplierName;
    private String vehicleNo;
    private LocalDate date;
    private LocalTime time;
    private String vehicalImg;
    private String remark;
    private String DmNo;
    private List<DailyMaterialItemDTO> materialItems;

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

    public List<DailyMaterialItemDTO> getMaterialItems() {
        return materialItems;
    }

    public void setMaterialItems(List<DailyMaterialItemDTO> materialItems) {
        this.materialItems = materialItems;
    }

    public String getDmNo() {
        return DmNo;
    }

    public void setDmNo(String dmNo) {
        DmNo = dmNo;
    }
}