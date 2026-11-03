package com.nagpurproperty.NagpurProperty.DTO.WorkerDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WorkerSiteDetailsDTO {

    private Long workerId;
    private String workerName;
    private String siteName;

    private Double dailyWage;
    private Double daysWorked;

    private Double totalAmount;
    private Double totalPaid;
    private Double remainingAmount;

    private List<WorkerPaymentHistoryDTO> paymentHistory;

    private List<WorkerAttendanceHistoryDTO> attendanceHistory;
}