package com.nagpurproperty.NagpurProperty.DTO.DailyMaterialDto;

public class DailyMaterialItemDTO {
    private String dailyMaterialName;
    private String unit;
    private int materialQty;

    public String getDailyMaterialName() { return dailyMaterialName; }
    public void setDailyMaterialName(String dailyMaterialName) { this.dailyMaterialName = dailyMaterialName; }
    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }
    public int getMaterialQty() { return materialQty; }
    public void setMaterialQty(int materialQty) { this.materialQty = materialQty; }
}
