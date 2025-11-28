package com.nagpurproperty.NagpurProperty.Entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class MachineEmi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double emiAmount;
    private LocalDate emiDate;
    private LocalDate emiClosedDate;

    @ManyToOne
    @JoinColumn(name = "machine_id")
    private AddMachine machine;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getEmiAmount() {
        return emiAmount;
    }

    public void setEmiAmount(Double emiAmount) {
        this.emiAmount = emiAmount;
    }

    public LocalDate getEmiDate() {
        return emiDate;
    }

    public void setEmiDate(LocalDate emiDate) {
        this.emiDate = emiDate;
    }

    public LocalDate getEmiClosedDate() {
        return emiClosedDate;
    }

    public void setEmiClosedDate(LocalDate emiClosedDate) {
        this.emiClosedDate = emiClosedDate;
    }

    public AddMachine getMachine() {
        return machine;
    }

    public void setMachine(AddMachine machine) {
        this.machine = machine;
    }
}
