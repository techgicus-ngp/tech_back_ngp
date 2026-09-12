package com.nagpurproperty.NagpurProperty.DTO.MachineDto.TripDto;

import java.time.LocalDate;

public class TripRequest {
    private String siteName;
    private LocalDate startDate;
    private LocalDate endDate;
    private Long machineId;
    private Long driverId;

    public String getSiteName() { return siteName; }
    public void setSiteName(String siteName) { this.siteName = siteName; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public Long getMachineId() { return machineId; }
    public void setMachineId(Long machineId) { this.machineId = machineId; }

    public Long getDriverId() { return driverId; }
    public void setDriverId(Long driverId) { this.driverId = driverId; }
}
