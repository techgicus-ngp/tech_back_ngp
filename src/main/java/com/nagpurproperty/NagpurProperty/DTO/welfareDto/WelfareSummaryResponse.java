package com.nagpurproperty.NagpurProperty.DTO.welfareDto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WelfareSummaryResponse {
    private Long engineerId;
    private String engineerName;
    private BigDecimal currentBalance;
    private BigDecimal totalCredits;
    private BigDecimal totalWithdrawals;
}
