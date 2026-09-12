package com.nagpurproperty.NagpurProperty.DTO.MachineDto.fuelDto;

import java.time.LocalDate;

public class DailyUsageRequest {
    private Long id;
    private Long vehicleId;
    private LocalDate date;

    private Double previousFuel;
    private Double fuelAdded;

    private Double previousReading;
    private Double currentReading;

    private Double preWorkingHr;
    private Double todayWorkingHr;
    private String currentReadingImg;
    private String billImg;
    private String dashBordImg;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(Long vehicleId) {
        this.vehicleId = vehicleId;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Double getPreviousFuel() {
        return previousFuel;
    }

    public void setPreviousFuel(Double previousFuel) {
        this.previousFuel = previousFuel;
    }

    public Double getFuelAdded() {
        return fuelAdded;
    }

    public void setFuelAdded(Double fuelAdded) {
        this.fuelAdded = fuelAdded;
    }

    public Double getPreviousReading() {
        return previousReading;
    }

    public void setPreviousReading(Double previousReading) {
        this.previousReading = previousReading;
    }

    public Double getCurrentReading() {
        return currentReading;
    }

    public void setCurrentReading(Double currentReading) {
        this.currentReading = currentReading;
    }

    public Double getPreWorkingHr() {
        return preWorkingHr;
    }

    public void setPreWorkingHr(Double preWorkingHr) {
        this.preWorkingHr = preWorkingHr;
    }

    public Double getTodayWorkingHr() {
        return todayWorkingHr;
    }

    public void setTodayWorkingHr(Double todayWorkingHr) {
        this.todayWorkingHr = todayWorkingHr;
    }

    public String getCurrentReadingImg() {
        return currentReadingImg;
    }

    public void setCurrentReadingImg(String currentReadingImg) {
        this.currentReadingImg = currentReadingImg;
    }

    public String getBillImg() {
        return billImg;
    }

    public void setBillImg(String billImg) {
        this.billImg = billImg;
    }

    public String getDashBordImg() {
        return dashBordImg;
    }

    public void setDashBordImg(String dashBordImg) {
        this.dashBordImg = dashBordImg;
    }

//    private Long machineId;
//    private Double fuelAdded;
//    private Double kmRun;
//    private Double hoursWorked;
//
//    public Long getMachineId() {
//        return machineId;
//    }
//
//    public void setMachineId(Long machineId) {
//        this.machineId = machineId;
//    }
//
//    public Double getFuelAdded() {
//        return fuelAdded;
//    }
//
//    public void setFuelAdded(Double fuelAdded) {
//        this.fuelAdded = fuelAdded;
//    }
//
//    public Double getKmRun() {
//        return kmRun;
//    }
//
//    public void setKmRun(Double kmRun) {
//        this.kmRun = kmRun;
//    }
//
//    public Double getHoursWorked() {
//        return hoursWorked;
//    }
//
//    public void setHoursWorked(Double hoursWorked) {
//        this.hoursWorked = hoursWorked;
//    }
}
