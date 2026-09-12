package com.nagpurproperty.NagpurProperty.DTO.TravelDto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class AllEngineerPetrolSummaryDto {
    private Long       engineerId;
    private String     engineerName;
    private Double     totalKmTravelled;
    private BigDecimal totalPetrolAmount;
}
