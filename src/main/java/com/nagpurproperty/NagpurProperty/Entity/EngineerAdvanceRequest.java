package com.nagpurproperty.NagpurProperty.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "advance_requests")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EngineerAdvanceRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "engineer_id",nullable = false)
    private Engineer engineer;

    @Column(nullable = false)
    private BigDecimal requestedAmount;

    private BigDecimal approvedAmount;

    private BigDecimal pendingRecoveryAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AdvanceReasonType reasonType;

    private String additionalReason;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reviewed_by_admin;")
    private Admin reviewedByAdmin;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reviewed_byAdmin")
    private SuperEnginner reviewedBySuperEngineer;

    private LocalDate  requestDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AdvanceStatus advanceStatus;

    private LocalDate paidDate;

    private String paymentRemark;

    @Enumerated(EnumType.STRING)
    private PaymentType paymentType;

    private String paymentReferenceNo;


    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        advanceStatus = AdvanceStatus.PENDING; // default status
    }

    public enum AdvanceReasonType{
        MEDICAL_EMERGENCY,
        PERSONAL_NEED,
        HOME_REPAIR,
        EDUCATION,
        OTHER
    }

    public enum AdvanceStatus{
        PENDING,
        APPROVED,
        REJECTED,
        PARTIALLY_RECOVERED,
        FULLY_RECOVERED
    }

    public enum PaymentType {
        CASH,
        BANK_TRANSFER,
        UPI,
        CHEQUE
    }

}
