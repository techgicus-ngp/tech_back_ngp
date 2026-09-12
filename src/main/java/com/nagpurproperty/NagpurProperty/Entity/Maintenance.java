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
    private String siteEngineerName;


    private String driverName;
    private String serviceEngineerName;
    private String phoneNo;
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

    public String getSiteEngineerName() {
        return siteEngineerName;
    }

    public void setSiteEngineerName(String siteEngineerName) {
        this.siteEngineerName = siteEngineerName;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public String getServiceEngineerName() {
        return serviceEngineerName;
    }

    public void setServiceEngineerName(String serviceEngineerName) {
        this.serviceEngineerName = serviceEngineerName;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }
}
