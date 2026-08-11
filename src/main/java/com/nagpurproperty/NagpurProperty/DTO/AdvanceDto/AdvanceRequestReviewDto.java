package com.nagpurproperty.NagpurProperty.DTO.AdvanceDto;

import com.nagpurproperty.NagpurProperty.Entity.EngineerAdvanceRequest;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class AdvanceRequestReviewDto {

    @NotNull(message = "Advance status is required")
    private EngineerAdvanceRequest.AdvanceStatus advanceStatus;

    @NotNull(message = "approved amount is required")
    @DecimalMin(value = "0.0", inclusive = false,
            message = "Approved amount must be greater than 0")
    private BigDecimal approveAmount;

    @NotNull(message = "Advance status is required")
    private EngineerAdvanceRequest.PaymentType paymentType;

    private String paymentReferenceNo;

    @Size(max = 500, message = "Review remark cannot exceed 500 characters")
    private String paymentRemark;
}
