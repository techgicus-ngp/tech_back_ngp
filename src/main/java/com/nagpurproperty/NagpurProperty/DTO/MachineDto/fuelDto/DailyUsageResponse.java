package com.nagpurproperty.NagpurProperty.DTO.MachineDto.fuelDto;

import java.time.LocalDate;

public class DailyUsageResponse {

    private Long id;
    private LocalDate date;
    private Double currentFuel;

    private Double fuelAdded;
    private String workDone;
    private Double fuelUsed;
    private Double remainingFuel;

    private Double kmRun;
    private Double hoursWorked;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Double getCurrentFuel() {
        return currentFuel;
    }

    public void setCurrentFuel(Double currentFuel) {
        this.currentFuel = currentFuel;
    }

    public Double getFuelAdded() {
        return fuelAdded;
    }

    public void setFuelAdded(Double fuelAdded) {
        this.fuelAdded = fuelAdded;
    }

    public String getWorkDone() {
        return workDone;
    }

    public void setWorkDone(String workDone) {
        this.workDone = workDone;
    }

    public Double getFuelUsed() {
        return fuelUsed;
    }

    public void setFuelUsed(Double fuelUsed) {
        this.fuelUsed = fuelUsed;
    }

    public Double getRemainingFuel() {
        return remainingFuel;
    }

    public void setRemainingFuel(Double remainingFuel) {
        this.remainingFuel = remainingFuel;
    }

    public Double getKmRun() {
        return kmRun;
    }

    public void setKmRun(Double kmRun) {
        this.kmRun = kmRun;
    }

    public Double getHoursWorked() {
        return hoursWorked;
    }

    public void setHoursWorked(Double hoursWorked) {
        this.hoursWorked = hoursWorked;
    }
}
