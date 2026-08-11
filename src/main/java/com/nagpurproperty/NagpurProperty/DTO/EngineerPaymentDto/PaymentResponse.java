package com.nagpurproperty.NagpurProperty.DTO.EngineerPaymentDto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PaymentResponse {
    private Long paymentId;
    private Long engineerId;
    private String engineerName;
    private Integer month;
    private Integer year;

    // Earnings
    private BigDecimal basicSalary;
    private BigDecimal petrolAllowance;

    // Deductions
    private BigDecimal absentDeduction;
    private BigDecimal halfDayDeduction;
    private BigDecimal lateDayDeduction;
    private BigDecimal advanceDeduction;
    private BigDecimal welfareDeduction;
    private BigDecimal totalDeduction;

    // Final
    private BigDecimal netPay;

    private BigDecimal originalNetPay;        // ← ADD system generated value, never changes
    private Boolean    isEdited;

    private String editRemark;

    private String editBy;

    // Attendance summary
    private Integer totalWorkingDays;
    private Integer presentDays;
    private Integer absentDays;
    private Integer halfDays;
    private Integer lateDays;
    private Double  totalKmTravelled;

    //  private Double overtimeHours;

    private String status;
    private LocalDate generatedDate;
    private LocalDate paidDate;
    private String   paidBy;
}