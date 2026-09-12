package com.nagpurproperty.NagpurProperty.DTO.MachineDto.EMIDto;

import java.time.LocalDate;

public class MachineEmiRequestDTO {

    private Double emiAmount;
    private LocalDate emiDate;
    private LocalDate emiClosedDate;
    private Long machineId;   // to link EMI with Machine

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

    public Long getMachineId() {
        return machineId;
    }

    public void setMachineId(Long machineId) {
        this.machineId = machineId;
    }
}
