package com.nagpurproperty.NagpurProperty.helper;

import com.nagpurproperty.NagpurProperty.DTO.ContractorDto.ContractorInstallmentDto;
import com.nagpurproperty.NagpurProperty.DTO.ContractorDto.ContractorResponseDto;
import com.nagpurproperty.NagpurProperty.Entity.Contractor;
import com.nagpurproperty.NagpurProperty.Entity.ContractorInstallment;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.InstallmentStatus;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ContractorHelper {

    public ContractorResponseDto mapToDto(Contractor contractor) {
        ContractorResponseDto dto = new ContractorResponseDto();
        dto.setId(contractor.getId());
        dto.setContractorName(contractor.getContractorName());
        dto.setSideName(contractor.getSideName());
        dto.setType(contractor.getType());
        dto.setAddedOn(contractor.getAddedOn());
        dto.setTotal(contractor.getTotal());
        dto.setContractorPaidAmount(contractor.getContractorPaidAmount());
        dto.setReamingAmount(contractor.getReamingAmount());

        List<ContractorInstallmentDto> installments = contractor.getContractorInstallments()
                .stream()
                .map(installment -> {
                    ContractorInstallmentDto iDto = new ContractorInstallmentDto();
                    iDto.setId(installment.getId());
                    iDto.setAmount(installment.getAmount());
                    iDto.setContractorPayDate(installment.getContractorPayDate());
                    iDto.setContractorPayStatus(InstallmentStatus.valueOf(installment.getContractorPayStatus().name()));
                    return iDto;
                })
                .toList();

        dto.setContractorInstallments(installments);
        return dto;
    }
    private ContractorInstallmentDto toInstallmentDto(ContractorInstallment entity, Double contractorRemainingAmount) {
        ContractorInstallmentDto dto = new ContractorInstallmentDto();
        dto.setId(entity.getId());
        dto.setContractorPayDate(entity.getContractorPayDate());
        dto.setAmount(entity.getAmount());
        dto.setRemark(entity.getRemark());
        dto.setContractorPayStatus(entity.getContractorPayStatus());
        dto.setRemainingAmount(contractorRemainingAmount);
        return dto;
    }

    public ContractorResponseDto toContractorDto(Contractor contractor) {
        ContractorResponseDto dto = new ContractorResponseDto();
        dto.setId(contractor.getId());
        dto.setContractorName(contractor.getContractorName());
        dto.setSideName(contractor.getSideName());
        dto.setType(contractor.getType());
        dto.setAddedOn(contractor.getAddedOn());
        dto.setTotal(contractor.getTotal());
        dto.setContractorPaidAmount(contractor.getContractorPaidAmount());
        dto.setReamingAmount(contractor.getReamingAmount());
        dto.setProjectId(contractor.getProject() != null ? contractor.getProject().getId() : null);

        List<ContractorInstallmentDto> installmentDtos = contractor.getContractorInstallments()
                .stream()
                .map(i -> toInstallmentDto(i, contractor.getReamingAmount()))
                .collect(Collectors.toList());
        dto.setContractorInstallments(installmentDtos);

        return dto;
    }

}
