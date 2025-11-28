package com.nagpurproperty.NagpurProperty.Entity;


import com.nagpurproperty.NagpurProperty.Entity.enumeration.FollowupTransferType;
import jakarta.persistence.*;

import java.time.OffsetDateTime;

@Entity
public class AdvocateFollowUpTransferHistory {

     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long historyId;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "followup_id", nullable = false)
     private AdvocateFollowUp followUp;

    // Previous employee (optional)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "from_employee_id")
    private EmployeeRegister fromEmployee;


    // New employee (required)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "to_employee_id", nullable = false)
    private EmployeeRegister toEmployee;

    @Enumerated(EnumType.STRING)
    @Column(name = "transfer_type", nullable = false)
    private FollowupTransferType transferType;

    @Column(name = "reason")
    private String reason;

    @Column(name = "transfer_at")
    private OffsetDateTime transferAt;


    public Long getHistoryId() {
        return historyId;
    }

    public void setHistoryId(Long historyId) {
        this.historyId = historyId;
    }

    public AdvocateFollowUp getFollowUp() {
        return followUp;
    }

    public void setFollowUp(AdvocateFollowUp followUp) {
        this.followUp = followUp;
    }

    public EmployeeRegister getFromEmployee() {
        return fromEmployee;
    }

    public void setFromEmployee(EmployeeRegister fromEmployee) {
        this.fromEmployee = fromEmployee;
    }

    public EmployeeRegister getToEmployee() {
        return toEmployee;
    }

    public void setToEmployee(EmployeeRegister toEmployee) {
        this.toEmployee = toEmployee;
    }

    public FollowupTransferType getTransferType() {
        return transferType;
    }

    public void setTransferType(FollowupTransferType transferType) {
        this.transferType = transferType;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public OffsetDateTime getTransferAt() {
        return transferAt;
    }

    public void setTransferAt(OffsetDateTime transferAt) {
        this.transferAt = transferAt;
    }
}
