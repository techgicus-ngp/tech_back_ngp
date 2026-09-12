package com.nagpurproperty.NagpurProperty.DTO.TravelDto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
public class EngineerDailyTravelDto {
    private LocalDate  attendanceDate;
    private Double     bikeReadingIn;
    private Double     bikeReadingOut;
    private Double     kmTravelled;
    private BigDecimal ratePerKm;      // ← rate used on this specific day
    private BigDecimal petrolAmount;   // km × rate
}
