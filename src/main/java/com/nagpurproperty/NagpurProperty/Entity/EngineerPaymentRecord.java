package com.nagpurproperty.NagpurProperty.Entity;


import jakarta.persistence.Entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EngineerPaymentRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "engineer_id")
    private Engineer engineer;

    private Integer paymentMonth;       // 1-12
    private Integer paymentYear;

    // ✅ Earning
    private BigDecimal basicSalary;
    private BigDecimal petrolAllowance;
//    private BigDecimal overtimeAmount;
  //  private BigDecimal grossPay;        // basicSalary + overtimeAmount

    // ❌ Deductions
    private BigDecimal absentDeduction;
    private BigDecimal halfDayDeduction;
    private BigDecimal lateDayDeduction;
    private BigDecimal advanceDeduction;
    private BigDecimal welfareDeduction;
    private BigDecimal totalDeduction;  // sum of all deductions

    // ✅ Final
    private BigDecimal netPay;

    // ── OVERRIDE AUDIT ───────────────────────────────
    // tracks what admin changed after system generated
    private BigDecimal originalNetPay;        // ← ADD system generated value, never changes
    private Boolean    isEdited = false;      // ← ADD was this record manually edited?

    @Column(columnDefinition = "TEXT")
    private String editRemark;                // ← ADD why admin changed it

    private String editBy;

    // Meta
    private Integer totalWorkingDays;
    private Integer presentDays;
    private Integer absentDays;
    private Integer halfDays;
    private Integer lateDays;
    private Double  totalKmTravelled;
    // private Double overtimeHours;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    private LocalDate generatedDate;
    private LocalDate paidDate;
    private String   paidBy;

    public enum PaymentStatus {
        GENERATED,
        PAID,
    }

}
