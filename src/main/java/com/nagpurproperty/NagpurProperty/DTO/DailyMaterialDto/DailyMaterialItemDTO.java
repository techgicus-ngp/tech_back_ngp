package com.nagpurproperty.NagpurProperty.DTO.DailyMaterialDto;

public class DailyMaterialItemDTO {
    private Long itemId;
    private String dailyMaterialName;
    private String unit;
    private int materialQty;
    private String size;
    private Double price;
    private Double total;
    private  String type;
    private boolean wrongitem;

    public Long getItemId() {
        return itemId;
    }

    public void setItemId(Long itemId) {
        this.itemId = itemId;
    }

    public String getDailyMaterialName() { return dailyMaterialName; }
    public void setDailyMaterialName(String dailyMaterialName) { this.dailyMaterialName = dailyMaterialName; }
    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }
    public int getMaterialQty() { return materialQty; }
    public void setMaterialQty(int materialQty) { this.materialQty = materialQty; }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isWrongitem() {
        return wrongitem;
    }

    public void setWrongitem(boolean wrongitem) {
        this.wrongitem = wrongitem;
    }

    @Override
    public String toString() {
        return "DailyMaterialItemDTO{" +
                "itemId=" + itemId +
                ", dailyMaterialName='" + dailyMaterialName + '\'' +
                ", unit='" + unit + '\'' +
                ", materialQty=" + materialQty +
                ", size='" + size + '\'' +
                ", price=" + price +
                ", total=" + total +
                '}';
    }
}
