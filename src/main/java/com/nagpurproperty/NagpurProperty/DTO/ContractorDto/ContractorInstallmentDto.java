package com.nagpurproperty.NagpurProperty.DTO.ContractorDto;

import com.nagpurproperty.NagpurProperty.Entity.ContractorInstallment;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.InstallmentStatus;

import java.time.LocalDate;

public class ContractorInstallmentDto {


    private Long id;
    private LocalDate contractorPayDate;
    private Double amount;
    private String remark;
    private InstallmentStatus contractorPayStatus;
    private Double remainingAmount;
    public ContractorInstallmentDto(){}
    public ContractorInstallmentDto(Long id, LocalDate contractorPayDate, Double amount, String remark,
                                    InstallmentStatus contractorPayStatus, Double remainingAmount) {
        this.id = id;
        this.contractorPayDate = contractorPayDate;
        this.amount = amount;
        this.remark = remark;
        this.contractorPayStatus = contractorPayStatus;
        this.remainingAmount = remainingAmount;
    }

    // ✅ Add static converter here


    // Getters and setters...

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDate getContractorPayDate() { return contractorPayDate; }
    public void setContractorPayDate(LocalDate contractorPayDate) { this.contractorPayDate = contractorPayDate; }
    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
    public InstallmentStatus getContractorPayStatus() { return contractorPayStatus; }
    public void setContractorPayStatus(InstallmentStatus contractorPayStatus) { this.contractorPayStatus = contractorPayStatus; }
    public Double getRemainingAmount() { return remainingAmount; }
    public void setRemainingAmount(Double remainingAmount) { this.remainingAmount = remainingAmount; }


}
