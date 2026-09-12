package com.nagpurproperty.NagpurProperty.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "welfare_withdrawal_requests")
@Data
public class WelfareWithdrawalRequest {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "engineer_id")
    private Engineer engineer;

    private BigDecimal requestedAmount;

    @Enumerated(EnumType.STRING)
    @Column(length = 100)
    private WithdrawalReason reason;

    private String additionalReason;

    @Enumerated(EnumType.STRING)
    private RequestStatus status;

    private String remark;

    private LocalDate requestDate;

    private LocalDate reviewedDate;

    @ManyToOne
    @JoinColumn(name = "reviewed_by_admin")
    private Admin reviewedByAdmin;

    @ManyToOne
    @JoinColumn(name = "reviewed_by_super_enginner")
    private SuperEnginner reviewedBySuperEngineer;

    public enum RequestStatus {
        PENDING,
        APPROVED,
        REJECTED
    }

    public enum WithdrawalReason {

        MEDICAL_EMERGENCY("Medical Emergency"),
        FAMILY_EMERGENCY("Family Emergency"),
        MARRIAGE_EXPENSES("Marriage Expenses"),
        CHILDREN_EDUCATION("Children Education"),
        HOUSE_CONSTRUCTION_OR_REPAIR("House Construction / Repair"),
        HOME_LOAN_REPAYMENT("Home Loan Repayment"),
        PERSONAL_FINANCIAL_NEED("Personal Financial Need"),
        BUSINESS_REQUIREMENT("Business Requirement"),
        AGRICULTURAL_REQUIREMENT("Agricultural Requirement"),
        RETIREMENT_BENEFIT("Retirement Benefit"),
        DEATH_IN_FAMILY("Death in Family"),
        NATURAL_DISASTER_RELIEF("Natural Disaster Relief"),
        OTHER("Other");

        private final String displayName;

        WithdrawalReason(String displayName) {
            this.displayName = displayName;
        }

        public String getDisplayName() {
            return displayName;
        }
    }
}
