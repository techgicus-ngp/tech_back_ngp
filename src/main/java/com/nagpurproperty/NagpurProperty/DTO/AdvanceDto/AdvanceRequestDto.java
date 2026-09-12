package com.nagpurproperty.NagpurProperty.DTO.AdvanceDto;

import com.nagpurproperty.NagpurProperty.Entity.EngineerAdvanceRequest;
import com.nagpurproperty.NagpurProperty.Entity.EngineerAdvanceRequest;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;


@Data
public class AdvanceRequestDto {

    @NotNull(message = "amount is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Salary must be greater than 0")
    private BigDecimal requestedAmount;

    @NotNull(message = "reason type is required")
    private EngineerAdvanceRequest.AdvanceReasonType reasonType;

    private String additionalReason;
}
