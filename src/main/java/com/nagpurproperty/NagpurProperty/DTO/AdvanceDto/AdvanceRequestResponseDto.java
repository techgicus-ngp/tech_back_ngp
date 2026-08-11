package com.nagpurproperty.NagpurProperty.DTO.AdvanceDto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.nagpurproperty.NagpurProperty.Entity.EngineerAdvanceRequest;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
public class AdvanceRequestResponseDto {
    private Long id;
    private Long engineerId;
    private String engineerName;
    private String phoneNo;
    private BigDecimal requestedAmount;
    private BigDecimal approvedAmount;
    private BigDecimal remainingAmount;
    private EngineerAdvanceRequest.AdvanceStatus advanceStatus;
    private EngineerAdvanceRequest.AdvanceReasonType reasonType;
    private String additionalReason;
    private LocalDate requestedDate;

    private String reviewedByName;
    private String reviewerRole;
    private LocalDate paidDate;
    private String paymentRemark;
    private EngineerAdvanceRequest.PaymentType paymentType;
    private String paymentReferenceNo;

    @JsonFormat(pattern = "dd-MM-yyyy HH:mm:ss")
    private LocalDateTime createdAt;
    private String message;

}
