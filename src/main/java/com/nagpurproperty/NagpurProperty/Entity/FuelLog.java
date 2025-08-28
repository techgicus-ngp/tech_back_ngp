package com.nagpurproperty.NagpurProperty.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class FuelLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long driverId;         // Reference to Driver
    private Long vehicleId;        // Reference to Vehicle
    private Double odometerReading; // KM Reading
    private Double fuelFilled;     // Liters
    private Double pricePerLiter;  // Optional
    private Double totalPrice;     // Optional
    private LocalDateTime filledAt; // When fuel was filled


    private String odometerReadingImage; // URL of odometer image
    private String petrolPumpImage;

    public FuelLog() {
        this.filledAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public Long getDriverId() { return driverId; }
    public void setDriverId(Long driverId) { this.driverId = driverId; }
    public Long getVehicleId() { return vehicleId; }
    public void setVehicleId(Long vehicleId) { this.vehicleId = vehicleId; }
    public Double getOdometerReading() { return odometerReading; }
    public void setOdometerReading(Double odometerReading) { this.odometerReading = odometerReading; }
    public Double getFuelFilled() { return fuelFilled; }
    public void setFuelFilled(Double fuelFilled) { this.fuelFilled = fuelFilled; }
    public Double getPricePerLiter() { return pricePerLiter; }
    public void setPricePerLiter(Double pricePerLiter) { this.pricePerLiter = pricePerLiter; }
    public Double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(Double totalPrice) { this.totalPrice = totalPrice; }
    public LocalDateTime getFilledAt() { return filledAt; }
    public void setFilledAt(LocalDateTime filledAt) { this.filledAt = filledAt; }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOdometerReadingImage() {
        return odometerReadingImage;
    }

    public void setOdometerReadingImage(String odometerReadingImage) {
        this.odometerReadingImage = odometerReadingImage;
    }

    public String getPetrolPumpImage() {
        return petrolPumpImage;
    }

    public void setPetrolPumpImage(String petrolPumpImage) {
        this.petrolPumpImage = petrolPumpImage;
    }
}
