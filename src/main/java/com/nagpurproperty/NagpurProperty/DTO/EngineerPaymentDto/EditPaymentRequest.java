package com.nagpurproperty.NagpurProperty.DTO.EngineerPaymentDto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class EditPaymentRequest {

    // admin can change any of these
    private BigDecimal petrolAllowance;
    private BigDecimal lateDayDeduction;
    private BigDecimal advanceDeduction;
//    private BigDecimal welfareDeduction;
//    private BigDecimal absentDeduction;
//    private BigDecimal halfDayDeduction;

    @NotBlank(message = "Remark is mandatory when editing payment")
    private String editRemark;// MANDATORY — why are you changing this?
}
