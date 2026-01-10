package com.nagpurproperty.NagpurProperty.Entity;


import com.nagpurproperty.NagpurProperty.Entity.enumeration.MachineUsageType;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Maintenance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Double triggerValue;
    @Enumerated(EnumType.STRING)
    private MachineUsageType usageType;
    private LocalDate serviceDate;
    private String status;
    private String billimage;

    @ManyToOne
    @JoinColumn(name = "machine_id")
    private AddMachine machine;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getTriggerValue() {
        return triggerValue;
    }

    public void setTriggerValue(Double triggerValue) {
        this.triggerValue = triggerValue;
    }


    public MachineUsageType getUsageType() {
        return usageType;
    }

    public void setUsageType(MachineUsageType usageType) {
        this.usageType = usageType;
    }

    public LocalDate getServiceDate() {
        return serviceDate;
    }

    public void setServiceDate(LocalDate serviceDate) {
        this.serviceDate = serviceDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public AddMachine getMachine() {
        return machine;
    }

    public void setMachine(AddMachine machine) {
        this.machine = machine;
    }

    public String getBillimage() {
        return billimage;
    }

    public void setBillimage(String billimage) {
        this.billimage = billimage;
    }
}
