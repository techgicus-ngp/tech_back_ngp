package com.nagpurproperty.NagpurProperty.DTO.MachineDto;

import java.time.LocalDateTime;

public class AverageHistoryDTO {
    private String date;
    private String time;
    private Double distanceTravelled;
    private Double fuelUsed;
    private Double mileage;

    public AverageHistoryDTO(String date, String time, Double distanceTravelled, Double fuelUsed, Double mileage) {
        this.date = date;
        this.time = time;
        this.distanceTravelled = distanceTravelled;
        this.fuelUsed = fuelUsed;
        this.mileage = mileage;
    }

    public String getDate() { return date; }
    public String getTime() { return time; }
    public Double getDistanceTravelled() { return distanceTravelled; }
    public Double getFuelUsed() { return fuelUsed; }
    public Double getMileage() { return mileage; }
}
