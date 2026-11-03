package com.nagpurproperty.NagpurProperty.DTO.WorkerDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WorkerPaymentHistoryDTO {

    private Long paymentId;
    private Double amountPaid;
    private LocalDate paymentDate;
    private String remark;
}