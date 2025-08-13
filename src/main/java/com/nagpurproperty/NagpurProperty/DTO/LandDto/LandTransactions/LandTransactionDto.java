package com.nagpurproperty.NagpurProperty.DTO.LandDto.LandTransactions;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.InstallmentStatus;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TransactionChange;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TransactionMadeBy;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public class LandTransactionDto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    private LocalDate transactionDate;
    private Double transactionAmount;
    private String note;
    @Enumerated(EnumType.STRING)
    private TransactionChange change;

    @Enumerated(EnumType.STRING)
    private TransactionMadeBy madeBy;

    @Enumerated(EnumType.STRING)
    private InstallmentStatus status;

    private LocalDate nextPaymentDateForPartner;
    private BigDecimal nextPaymentAmountForPartner;
    private String remarkForPartner;

    public LandTransactionDto(){}

//    public LandTransactionDto(Long id, LocalDate transactionDate, Double transactionAmount, String note, TransactionChange change, TransactionMadeBy madeBy, InstallmentStatus status) {
//        this.id = id;
//        this.transactionDate = transactionDate;
//        this.transactionAmount = transactionAmount;
//        this.note = note;
//        this.change = change;
//        this.madeBy = madeBy;
//        this.status = status;
//    }


    public LandTransactionDto(Long id, LocalDate transactionDate, Double transactionAmount, String note, TransactionChange change, TransactionMadeBy madeBy, InstallmentStatus status, LocalDate nextPaymentDateForPartner, BigDecimal nextPaymentAmountForPartner, String remarkForPartner) {
        this.id = id;
        this.transactionDate = transactionDate;
        this.transactionAmount = transactionAmount;
        this.note = note;
        this.change = change;
        this.madeBy = madeBy;
        this.status = status;
        this.nextPaymentDateForPartner = nextPaymentDateForPartner;
        this.nextPaymentAmountForPartner = nextPaymentAmountForPartner;
        this.remarkForPartner = remarkForPartner;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDate transactionDate) {
        this.transactionDate = transactionDate;
    }

    public Double getTransactionAmount() {
        return transactionAmount;
    }

    public void setTransactionAmount(Double transactionAmount) {
        this.transactionAmount = transactionAmount;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public TransactionChange getChange() {
        return change;
    }

    public void setChange(TransactionChange change) {
        this.change = change;
    }

    public TransactionMadeBy getMadeBy() {
        return madeBy;
    }

    public void setMadeBy(TransactionMadeBy madeBy) {
        this.madeBy = madeBy;
    }

    public InstallmentStatus getStatus() {
        return status;
    }

    public void setStatus(InstallmentStatus status) {
        this.status = status;
    }

    public LocalDate getNextPaymentDateForPartner() {
        return nextPaymentDateForPartner;
    }

    public void setNextPaymentDateForPartner(LocalDate nextPaymentDateForPartner) {
        this.nextPaymentDateForPartner = nextPaymentDateForPartner;
    }

    public BigDecimal getNextPaymentAmountForPartner() {
        return nextPaymentAmountForPartner;
    }

    public void setNextPaymentAmountForPartner(BigDecimal nextPaymentAmountForPartner) {
        this.nextPaymentAmountForPartner = nextPaymentAmountForPartner;
    }

    public String getRemarkForPartner() {
        return remarkForPartner;
    }

    public void setRemarkForPartner(String remarkForPartner) {
        this.remarkForPartner = remarkForPartner;
    }

    @Override
    public String toString() {
        return "LandTransactionDto{" +
                "id=" + id +
                ", transactionDate=" + transactionDate +
                ", transactionAmount=" + transactionAmount +
                ", note='" + note + '\'' +
                ", change=" + change +
                ", madeBy=" + madeBy +
                ", status=" + status +
                '}';
    }
}