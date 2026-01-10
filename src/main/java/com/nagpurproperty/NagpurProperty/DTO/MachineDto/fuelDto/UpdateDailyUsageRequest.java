package com.nagpurproperty.NagpurProperty.DTO.MachineDto.fuelDto;

public class UpdateDailyUsageRequest {

    private Double fuelAdded;
    private Double kmRun;
    private Double hoursWorked;

    public Double getFuelAdded() {
        return fuelAdded;
    }

    public void setFuelAdded(Double fuelAdded) {
        this.fuelAdded = fuelAdded;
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
