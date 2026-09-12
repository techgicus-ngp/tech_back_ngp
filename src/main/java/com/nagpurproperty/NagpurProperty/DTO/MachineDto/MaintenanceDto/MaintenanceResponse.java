package com.nagpurproperty.NagpurProperty.DTO.MachineDto.MaintenanceDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.MachineUsageType;

import java.time.LocalDate;

public class MaintenanceResponse {

    private Long id;
    private Long machineId;
    private String MachineName;
    private MachineUsageType usageType;
    private Double triggerValue;
    private LocalDate serviceDate;
    private String status;
    private String billimage;
    private String siteEngineerName;
    private String driverName;
    private String serviceEngineerName;
    private String phoneNo;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getMachineId() {
        return machineId;
    }

    public void setMachineId(Long machineId) {
        this.machineId = machineId;
    }

    public String getMachineName() {
        return MachineName;
    }

    public void setMachineName(String machineName) {
        MachineName = machineName;
    }

    public String getBillimage() {
        return billimage;
    }

    public void setBillimage(String billimage) {
        this.billimage = billimage;
    }

    public MachineUsageType getUsageType() {
        return usageType;
    }

    public void setUsageType(MachineUsageType usageType) {
        this.usageType = usageType;
    }

    public Double getTriggerValue() {
        return triggerValue;
    }

    public void setTriggerValue(Double triggerValue) {
        this.triggerValue = triggerValue;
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
