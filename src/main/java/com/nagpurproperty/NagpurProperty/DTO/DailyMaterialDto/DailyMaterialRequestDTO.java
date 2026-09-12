package com.nagpurproperty.NagpurProperty.DTO.DailyMaterialDto;

import java.util.List;

public class DailyMaterialRequestDTO {


    private Long vendorId;
    private String supplierName;
    private String vehicleNo;
    private String siteName;
    private String vehicalImg;
    private String engineerName;
    private String remark;
    private String DmNo;
    private List<DailyMaterialItemDTO> materialItems;

    public Long getVendorId() {
        return vendorId;
    }

    public void setVendorId(Long vendorId) {
        this.vendorId = vendorId;
    }

    public String getDmNo() {
        return DmNo;
    }

    public void setDmNo(String dmNo) {
        DmNo = dmNo;
    }

    public String getSupplierName() { return supplierName; }
    public void setSupplierName(String supplierName) { this.supplierName = supplierName; }
    public String getVehicleNo() { return vehicleNo; }
    public void setVehicleNo(String vehicleNo) { this.vehicleNo = vehicleNo; }
    public String getSiteName() { return siteName; }
    public void setSiteName(String siteName) { this.siteName = siteName; }
    public String getVehicalImg() { return vehicalImg; }
    public void setVehicalImg(String vehicalImg) { this.vehicalImg = vehicalImg; }
    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }

    public String getEngineerName() {
        return engineerName;
    }

    public void setEngineerName(String engineerName) {
        this.engineerName = engineerName;
    }

    public List<DailyMaterialItemDTO> getMaterialItems() { return materialItems; }
    public void setMaterialItems(List<DailyMaterialItemDTO> materialItems) { this.materialItems = materialItems; }

    @Override
    public String toString() {
        return "DailyMaterialRequestDTO{" +
                "vendorId=" + vendorId +
                ", supplierName='" + supplierName + '\'' +
                ", vehicleNo='" + vehicleNo + '\'' +
                ", siteName='" + siteName + '\'' +
                ", vehicalImg='" + vehicalImg + '\'' +
                ", engineerName='" + engineerName + '\'' +
                ", remark='" + remark + '\'' +
                ", DmNo='" + DmNo + '\'' +
                ", materialItems=" + materialItems +
                '}';
    }
}