package com.nagpurproperty.NagpurProperty.DTO.WorkerDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.AttendanceType;

import java.time.LocalDate;

public class WorkerAttendanceResponseDTO {
    private Long id;
    private LocalDate date;
    private AttendanceType attendanceType;
    private String workerName;
    private Double daysWorked;
    private String siteName;

    public WorkerAttendanceResponseDTO(Long id, LocalDate date, AttendanceType attendanceType, String workerName, Double daysWorked, String siteName) {
        this.id = id;
        this.date = date;
        this.attendanceType = attendanceType;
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

    public AttendanceType getAttendanceType() {
        return attendanceType;
    }

    public void setAttendanceType(AttendanceType attendanceType) {
        this.attendanceType = attendanceType;
    }

    public String getWorkerName() {
        return workerName;
    }

    public void setWorkerName(String workerName) {
        this.workerName = workerName;
    }

    public Double getDaysWorked() {
        return daysWorked;
    }

    public void setDaysWorked(Double daysWorked) {
        this.daysWorked = daysWorked;
    }

    public String getSiteName() {
        return siteName;
    }

    public void setSiteName(String siteName) {
        this.siteName = siteName;
    }
}
