package com.nagpurproperty.NagpurProperty.DTO.MachineDto;

public class FuelLogResponseDto {
    private Long id;
    private String driverName;
    private String machineName;
    private Double odometerReading;
    private Double fuelFilled;
    private Double pricePerLiter;
    private Double totalPrice;
    private String date;  // formatted date
    private String time;  // formatted time

    public FuelLogResponseDto(Long id, String driverName, String machineName,
                              Double odometerReading, Double fuelFilled,
                              Double pricePerLiter, Double totalPrice,
                              String date, String time) {
        this.id = id;
        this.driverName = driverName;
        this.machineName = machineName;
        this.odometerReading = odometerReading;
        this.fuelFilled = fuelFilled;
        this.pricePerLiter = pricePerLiter;
        this.totalPrice = totalPrice;
        this.date = date;
        this.time = time;
    }

    // getters


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public String getMachineName() {
        return machineName;
    }

    public void setMachineName(String machineName) {
        this.machineName = machineName;
    }

    public Double getOdometerReading() {
        return odometerReading;
    }

    public void setOdometerReading(Double odometerReading) {
        this.odometerReading = odometerReading;
    }

    public Double getFuelFilled() {
        return fuelFilled;
    }

    public void setFuelFilled(Double fuelFilled) {
        this.fuelFilled = fuelFilled;
    }

    public Double getPricePerLiter() {
        return pricePerLiter;
    }

    public void setPricePerLiter(Double pricePerLiter) {
        this.pricePerLiter = pricePerLiter;
    }

    public Double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }
}
