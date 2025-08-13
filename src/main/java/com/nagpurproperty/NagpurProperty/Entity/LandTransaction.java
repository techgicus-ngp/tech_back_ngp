package com.nagpurproperty.NagpurProperty.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.InstallmentStatus;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TransactionChange;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TransactionMadeBy;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class LandTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    private LocalDate transactionDate;
    private Double transactionAmount;
    private String note;
    @Enumerated(EnumType.STRING)
    @Column(name = "transaction_change")
    private TransactionChange change;

    @Enumerated(EnumType.STRING)
    private TransactionMadeBy madeBy;

    @Enumerated(EnumType.STRING)
    private InstallmentStatus status;
    private LocalDate nextPaymentDateForPartner;
    private BigDecimal nextPaymentAmountForPartner;
    private String remarkForPartner;

    @ManyToOne(fetch = FetchType.EAGER)
    @JsonIgnoreProperties

    @JoinColumn(name = "partner_id")
    @JsonBackReference
    private Partner partner;


    @ManyToOne
    @JsonBackReference
    @JoinColumn(name = "person_id")
    private Person person;
    @ManyToOne
    @JoinColumn(name = "land_id")
    @JsonBackReference
    private Land land;

//    @ManyToOne
//    @JoinColumn(name = "land_id")
//    @JsonIgnoreProperties("landTransactions")
//    private Land land;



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

    public Partner getPartner() {
        return partner;
    }

    public void setPartner(Partner partner) {
        this.partner = partner;
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    public Land getLand() {
        return land;
    }

    public void setLand(Land land) {
        this.land = land;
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
}
