package com.nagpurproperty.NagpurProperty.DTO.MachineDto;

import java.time.LocalDate;

public class AddMachineDto {
    private Long id;
    private String machineName;
    private String mechinetype;
    private String manufacturer;
    private String model;
    private String manufactureringYear;
    private String serialNumber;
    private LocalDate purchaseDate;
    private Double purchasePrice;
    private String currentLocation;
    private String operatorName;
    private String fuleCapacity;
    private String description;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMachineName() {
        return machineName;
    }

    public void setMachineName(String machineName) {
        this.machineName = machineName;
    }

    public String getMechinetype() {
        return mechinetype;
    }

    public void setMechinetype(String mechinetype) {
        this.mechinetype = mechinetype;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getManufactureringYear() {
        return manufactureringYear;
    }

    public void setManufactureringYear(String manufactureringYear) {
        this.manufactureringYear = manufactureringYear;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public LocalDate getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(LocalDate purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public Double getPurchasePrice() {
        return purchasePrice;
    }

    public void setPurchasePrice(Double purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public void setCurrentLocation(String currentLocation) {
        this.currentLocation = currentLocation;
    }

    public String getOperatorName() {
        return operatorName;
    }

    public void setOperatorName(String operatorName) {
        this.operatorName = operatorName;
    }

    public String getFuleCapacity() {
        return fuleCapacity;
    }

    public void setFuleCapacity(String fuleCapacity) {
        this.fuleCapacity = fuleCapacity;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
