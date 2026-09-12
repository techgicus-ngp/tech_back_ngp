package com.nagpurproperty.NagpurProperty.DTO.MachineDto.EMIDto;

import java.time.LocalDate;

public class MachineEmiResponseDTO {

    private Long id;
    private Double emiAmount;
    private LocalDate emiDate;
    private LocalDate emiClosedDate;
    private Long machineId;

    private String machineName;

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

    public String getMachineName() {
        return machineName;
    }

    public void setMachineName(String machineName) {
        this.machineName = machineName;
    }

    public Long getMachineId() {
        return machineId;
    }

    public void setMachineId(Long machineId) {
        this.machineId = machineId;
    }
}
