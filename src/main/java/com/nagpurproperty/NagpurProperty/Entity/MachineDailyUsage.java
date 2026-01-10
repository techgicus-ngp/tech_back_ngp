package com.nagpurproperty.NagpurProperty.Entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class MachineDailyUsage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private AddMachine machine;
    private LocalDate date;
    private Double fuelAdded;
    private Double kmRun;
    private Double hoursWorked;
    private Double fuelUsed;
    private Double remainingFuel;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public AddMachine getMachine() {
        return machine;
    }

    public void setMachine(AddMachine machine) {
        this.machine = machine;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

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
}
