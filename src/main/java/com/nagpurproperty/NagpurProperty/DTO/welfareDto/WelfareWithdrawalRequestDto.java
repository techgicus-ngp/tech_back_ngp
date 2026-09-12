package com.nagpurproperty.NagpurProperty.DTO.welfareDto;

import com.nagpurproperty.NagpurProperty.Entity.WelfareWithdrawalRequest;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class WelfareWithdrawalRequestDto {

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "1.0", message = "Amount must be greater than zero")
    private BigDecimal amount;

    @NotNull(message = "Withdrawal reason is required")
    private WelfareWithdrawalRequest.WithdrawalReason withdrawalReason;

    @Size(max = 500, message = "Remarks cannot exceed 500 characters")
    private String remarks;
}
