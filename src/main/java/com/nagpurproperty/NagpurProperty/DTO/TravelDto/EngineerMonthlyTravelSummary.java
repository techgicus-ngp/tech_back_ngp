package com.nagpurproperty.NagpurProperty.DTO.TravelDto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

// Monthly summary — remove single ratePerKm, each day has its own
@Data
@AllArgsConstructor
public class EngineerMonthlyTravelSummary {
    private Long       engineerId;
    private String     engineerName;
    private Integer    month;
    private Integer    year;
    private List<EngineerDailyTravelDto> dailyLog;
    private Double     totalKmTravelled;
    private BigDecimal totalPetrolAmount; // sum of all daily petrol amounts
}
