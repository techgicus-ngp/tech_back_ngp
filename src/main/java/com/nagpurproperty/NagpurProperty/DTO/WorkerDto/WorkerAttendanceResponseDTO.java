package com.nagpurproperty.NagpurProperty.DTO.WorkerDto;

import java.time.LocalDate;

public class WorkerAttendanceResponseDTO {
    private Long id;
    private LocalDate date;
    private boolean present;
    private String workerName;
    private Integer daysWorked;
    private String siteName;

    public WorkerAttendanceResponseDTO(Long id, LocalDate date, boolean present, String workerName, Integer daysWorked, String siteName) {
        this.id = id;
        this.date = date;
        this.present = present;
        this.workerName = workerName;
        this.daysWorked = daysWorked;
        this.siteName = siteName;
    }

    // getters and setters


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public boolean isPresent() {
        return present;
    }

    public void setPresent(boolean present) {
        this.present = present;
    }

    public String getWorkerName() {
        return workerName;
    }

    public void setWorkerName(String workerName) {
        this.workerName = workerName;
    }

    public Integer getDaysWorked() {
        return daysWorked;
    }

    public void setDaysWorked(Integer daysWorked) {
        this.daysWorked = daysWorked;
    }

    public String getSiteName() {
        return siteName;
    }

    public void setSiteName(String siteName) {
        this.siteName = siteName;
    }
}
