package com.nagpurproperty.NagpurProperty.DTO.DailyMaterialDto;

import java.util.List;

public class BulkMaterialItemPriceUpdateDTO {

    private List<UpdateDailyMaterialPriceDTO> items;

    public List<UpdateDailyMaterialPriceDTO> getItems() {
        return items;
    }

    public void setItems(List<UpdateDailyMaterialPriceDTO> items) {
        this.items = items;
    }
}
