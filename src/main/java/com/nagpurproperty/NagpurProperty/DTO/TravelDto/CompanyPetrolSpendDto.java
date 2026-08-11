package com.nagpurproperty.NagpurProperty.DTO.TravelDto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class CompanyPetrolSpendDto {
    private Integer    month;
    private Integer    year;
    private Double     totalKmAllEngineers;
    private BigDecimal totalPetrolSpend;
    private Integer    totalEngineers;      // how many engineers travelled
}
