package com.nagpurproperty.NagpurProperty.DTO.VehicleEntryDto;

public class PoNumberDto {
    private String poNumber;
    private String siteName;

    // Constructor
    public PoNumberDto(String poNumber, String siteName) {
        this.poNumber = poNumber;
        this.siteName = siteName;
    }

    // Getters
    public String getPoNumber() {
        return poNumber;
    }

    public String getSiteName() {
        return siteName;
    }
}
