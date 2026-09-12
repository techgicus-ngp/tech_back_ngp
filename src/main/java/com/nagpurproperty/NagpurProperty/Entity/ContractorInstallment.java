package com.nagpurproperty.NagpurProperty.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.InstallmentStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.*;

import java.time.LocalDate;
@Entity
public class ContractorInstallment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "payment_Date")
    private LocalDate contractorPayDate;

    @Column(name = "contractor_amount")
    private Double  Amount;

    @Column(name = "remark")
    private String remark;

    @Enumerated(EnumType.STRING)
    @Column(name = "contractor_status")
    private InstallmentStatus contractorPayStatus;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contractor_id")
    @JsonBackReference // Use this on the child side
    private Contractor contractor;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getContractorPayDate() {
        return contractorPayDate;
    }

    public void setContractorPayDate(LocalDate contractorPayDate) {
        this.contractorPayDate = contractorPayDate;
    }

    public Double getAmount() {
        return Amount;
    }

    public void setAmount(Double amount) {
        Amount = amount;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public InstallmentStatus getContractorPayStatus() {
        return contractorPayStatus;
    }

    public void setContractorPayStatus(InstallmentStatus contractorPayStatus) {
        this.contractorPayStatus = contractorPayStatus;
    }

    public Contractor getContractor() {
        return contractor;
    }

    public void setContractor(Contractor contractor) {
        this.contractor = contractor;
    }
}