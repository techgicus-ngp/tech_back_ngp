package com.nagpurproperty.NagpurProperty.DTO.WorkerDto;

import java.time.LocalDate;

public class AttendanceRequest {
    private Long workerId;
    private LocalDate date ;
    private boolean present;

    public Long getWorkerId() {
        return workerId;
    }

    public void setWorkerId(Long workerId) {
        this.workerId = workerId;
    }

    public boolean isPresent() {
        return present;
    }

    public void setPresent(boolean present) {
        this.present = present;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}
