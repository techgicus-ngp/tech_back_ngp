package com.nagpurproperty.NagpurProperty.DTO;

public class IssueUpdateRequest {
    private String issuefrom;
    private String issueto;
    private String productname;
    private Double qty;

    // getters and setters


    public String getIssuefrom() {
        return issuefrom;
    }

    public void setIssuefrom(String issuefrom) {
        this.issuefrom = issuefrom;
    }

    public String getIssueto() {
        return issueto;
    }

    public void setIssueto(String issueto) {
        this.issueto = issueto;
    }

    public String getProductname() {
        return productname;
    }

    public void setProductname(String productname) {
        this.productname = productname;
    }

    public Double getQty() {
        return qty;
    }

    public void setQty(Double qty) {
        this.qty = qty;
    }
}
