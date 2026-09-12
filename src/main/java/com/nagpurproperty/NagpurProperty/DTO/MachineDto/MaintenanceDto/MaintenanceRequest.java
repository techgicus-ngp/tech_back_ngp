package com.nagpurproperty.NagpurProperty.DTO.MachineDto.MaintenanceDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.MachineUsageType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.time.LocalDate;

public class MaintenanceRequest {

    private Long machineId;
    private Double triggerValue;
    @Enumerated(EnumType.STRING)
    private MachineUsageType usageType;
    private LocalDate serviceDate;
    private String status;
    private String billimage;

    public Long getMachineId() {
        return machineId;
    }

    public void setMachineId(Long machineId) {
        this.machineId = machineId;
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

    public String getBillimage() {
        return billimage;
    }

    public void setBillimage(String billimage) {
        this.billimage = billimage;
    }
}
