package com.nagpurproperty.NagpurProperty.Entity;



import com.nagpurproperty.NagpurProperty.Entity.enumeration.PaymentStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;


@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "engineer_payment_transaction")
public class EngineerPaymentTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;

    @ManyToOne
    @JoinColumn(name = "engineer_id")
    private Engineer engineer;

    // The month for which payment is calculated (first day of that month)
    private LocalDate paymentMonth;

    private Double daysWorked;

    private BigDecimal salaryPerDay;

    private BigDecimal totalAmountPayable;

    private BigDecimal amountPaid;

    private BigDecimal pendingAmount;

    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;

    private String remarks;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;


}
