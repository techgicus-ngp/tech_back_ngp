package com.nagpurproperty.NagpurProperty.DTO.welfareDto;


import com.nagpurproperty.NagpurProperty.Entity.WelfareTransaction;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class WelfareTransactionResponse {
    private Long transactionId;

    private Long engineerId;

    private String engineerName;

    private WelfareTransaction.TransactionType transactionType;

    private BigDecimal amount;

    private BigDecimal balanceBefore;

    private BigDecimal balanceAfter;

    private String remark;

    private LocalDate transactionDate;
}
