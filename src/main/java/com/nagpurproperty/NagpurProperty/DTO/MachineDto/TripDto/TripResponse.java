package com.nagpurproperty.NagpurProperty.DTO.MachineDto.TripDto;


import java.time.LocalDate;

public class TripResponse {
    private Long id;
    private String siteName;
    private LocalDate startDate;
    private LocalDate endDate;
    private String machineName;
    private String driverName;
    private String email;
    private String driverStatus;
    public TripResponse(){}
    public TripResponse(Long id, String siteName, LocalDate startDate, LocalDate endDate, String machineName, String driverName, String email, String driverStatus) {
        this.id = id;
        this.siteName = siteName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.machineName = machineName;
        this.driverName = driverName;
        this.email = email;
        this.driverStatus = driverStatus;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSiteName() {
        return siteName;
    }

    public void setSiteName(String siteName) {
        this.siteName = siteName;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getMachineName() {
        return machineName;
    }

    public void setMachineName(String machineName) {
        this.machineName = machineName;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDriverStatus() {
        return driverStatus;
    }

    public void setDriverStatus(String driverStatus) {
        this.driverStatus = driverStatus;
    }
}
