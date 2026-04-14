package com.nagpurproperty.NagpurProperty.DTO.MachineDto.fuelDto;

import java.time.LocalDate;

public class DailyUsageResponse {

    private Long id;
    private Long vehicleId;
    private LocalDate date;

    private Double previousFuel;
    private Double fuelAdded;
    private Double totalfule;

    private Double previousReading;
    private Double currentReading;

    private Double useReading;
    private Double preWorkingHr;
    private Double totalworkingHr;

    private Double difference;
    private String status;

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

    public Double getTotalfule() {
        return totalfule;
    }

    public void setTotalfule(Double totalfule) {
        this.totalfule = totalfule;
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

    public Double getUseReading() {
        return useReading;
    }

    public void setUseReading(Double useReading) {
        this.useReading = useReading;
    }

    public Double getTotalworkingHr() {
        return totalworkingHr;
    }

    public void setTotalworkingHr(Double totalworkingHr) {
        this.totalworkingHr = totalworkingHr;
    }

    public Double getDifference() {
        return difference;
    }

    public void setDifference(Double difference) {
        this.difference = difference;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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

    public Double getPreWorkingHr() {
        return preWorkingHr;
    }

    public void setPreWorkingHr(Double preWorkingHr) {
        this.preWorkingHr = preWorkingHr;
    }

    //    private Long id;
//    private LocalDate date;
//    private Double currentFuel;
//
//    private Double fuelAdded;
//    private String workDone;
//    private Double fuelUsed;
//    private Double remainingFuel;
//
//    private Double kmRun;
//    private Double hoursWorked;
//
//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public LocalDate getDate() {
//        return date;
//    }
//
//    public void setDate(LocalDate date) {
//        this.date = date;
//    }
//
//    public Double getCurrentFuel() {
//        return currentFuel;
//    }
//
//    public void setCurrentFuel(Double currentFuel) {
//        this.currentFuel = currentFuel;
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
//    public String getWorkDone() {
//        return workDone;
//    }
//
//    public void setWorkDone(String workDone) {
//        this.workDone = workDone;
//    }
//
//    public Double getFuelUsed() {
//        return fuelUsed;
//    }
//
//    public void setFuelUsed(Double fuelUsed) {
//        this.fuelUsed = fuelUsed;
//    }
//
//    public Double getRemainingFuel() {
//        return remainingFuel;
//    }
//
//    public void setRemainingFuel(Double remainingFuel) {
//        this.remainingFuel = remainingFuel;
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
