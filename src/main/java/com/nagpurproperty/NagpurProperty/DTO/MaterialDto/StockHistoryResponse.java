package com.nagpurproperty.NagpurProperty.DTO.MaterialDto;

import java.util.List;

public class StockHistoryResponse {
    private int totalQty;
    private List<AddStockMaterialResponse> stocks;

    // getters and setters


    public int getTotalQty() {
        return totalQty;
    }

    public void setTotalQty(int totalQty) {
        this.totalQty = totalQty;
    }

    public List<AddStockMaterialResponse> getStocks() {
        return stocks;
    }

    public void setStocks(List<AddStockMaterialResponse> stocks) {
        this.stocks = stocks;
    }
}
