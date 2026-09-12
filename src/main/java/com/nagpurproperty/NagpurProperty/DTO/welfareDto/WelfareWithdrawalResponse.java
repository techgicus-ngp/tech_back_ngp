package com.nagpurproperty.NagpurProperty.DTO.welfareDto;

import com.nagpurproperty.NagpurProperty.Entity.WelfareWithdrawalRequest;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class WelfareWithdrawalResponse {

    private Long id;

    private String engineerName;

    private BigDecimal requestedAmount;

    private WelfareWithdrawalRequest.WithdrawalReason withdrawalReason;

    private String additionalReason;

    private String remarks;

    private WelfareWithdrawalRequest.RequestStatus status;

    private LocalDate requestDate;

    private LocalDate reviewedDate;

    private String reviewerName;
    private String reviewerRole;


}
