package com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.request;

import java.time.LocalDate;

public class HolidayRequest {

    private LocalDate date;

    private String description;

    public HolidayRequest(LocalDate date, String description) {
        this.date = date;
        this.description = description;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}