package com.nagpurproperty.NagpurProperty.DTO.EngineerPaymentDto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentGenerateRequest {

    @NotNull
    private Long engineerId;    // null = generate for all engineers

    @NotNull
    @Min(1) @Max(12)
    private Integer month;

    @NotNull
    private Integer year;
}
