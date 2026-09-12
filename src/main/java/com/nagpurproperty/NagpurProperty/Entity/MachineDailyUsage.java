package com.nagpurproperty.NagpurProperty.Entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class MachineDailyUsage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long vehicleId;
    private LocalDate date;

    private Double previousFuel;
    private Double fuelAdded;
    private Double totalFuel;

    private Double previousReading;
    private Double currentReading;
    private Double useReading;

    private Double preWorkingHr;
    private Double todayWorkingHr;

    private Double difference;
    private String status;
    private String currentReadingImg;
    private String billImg;
    private String dashBordImg;


    @ManyToOne
    private AddMachine machine;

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

    public Double getTotalFuel() {
        return totalFuel;
    }

    public void setTotalFuel(Double totalFuel) {
        this.totalFuel = totalFuel;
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

    public AddMachine getMachine() {
        return machine;
    }

    public void setMachine(AddMachine machine) {
        this.machine = machine;
    }
//    private LocalDate date;
//    private Double fuelAdded;
//    private Double kmRun;
//    private Double hoursWorked;
//    private Double fuelUsed;
//    private Double remainingFuel;
//
//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public AddMachine getMachine() {
//        return machine;
//    }
//
//    public void setMachine(AddMachine machine) {
//        this.machine = machine;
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
}
