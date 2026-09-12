package com.nagpurproperty.NagpurProperty.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "welfare_transactions")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class WelfareTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "engineer_id")
    private Engineer engineer;

    @Enumerated(EnumType.STRING)
    private TransactionType transactionType;

    private BigDecimal amount;

    private BigDecimal balanceBefore;

    private BigDecimal balanceAfter;

    private String remark;

    private LocalDate transactionDate;

    public enum TransactionType {
        CREDIT,     // Monthly deduction added to welfare
        WITHDRAWAL,// Employee withdraws welfare
        OPENING_BALANCE
        //BALANCE_ADJUSTMENT
    }
}
