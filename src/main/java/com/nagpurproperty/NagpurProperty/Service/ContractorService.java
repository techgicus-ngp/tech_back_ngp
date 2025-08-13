package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.ContractorDto.AllContractorResponseDto;
import com.nagpurproperty.NagpurProperty.DTO.ContractorDto.ContractorInstallmentDto;
import com.nagpurproperty.NagpurProperty.DTO.ContractorDto.ContractorRequestDto;
import com.nagpurproperty.NagpurProperty.DTO.ContractorDto.ContractorResponseDto;
import com.nagpurproperty.NagpurProperty.Entity.Contractor;
import com.nagpurproperty.NagpurProperty.Entity.ContractorInstallment;
import com.nagpurproperty.NagpurProperty.Entity.Project;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.InstallmentStatus;
import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
import com.nagpurproperty.NagpurProperty.Repository.ContractorInstallmentRepository;
import com.nagpurproperty.NagpurProperty.Repository.ContractorRepository;
import com.nagpurproperty.NagpurProperty.Repository.ProjectRepository;
import com.nagpurproperty.NagpurProperty.helper.ContractorHelper;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class ContractorService {
    @Autowired
    private ContractorRepository contractorRepository;

    @Autowired
    private ContractorInstallmentRepository contractorInstallmentRepository;

    private static final Logger logger = LoggerFactory.getLogger(ContractorService.class);

    @Autowired
    private ProjectRepository projectRepository;


    @Autowired
    private ContractorHelper contractorHelper;
    public List<Contractor> getAllContractors() {
        return contractorRepository.findAll();
    }


public ContractorResponseDto createContractor(Long projectId, ContractorRequestDto contractorDto) {
    Project project = projectRepository.findById(projectId)
            .orElseThrow(() -> new ResourceNotFoundException("Project not found"));

    double total = contractorDto.getTotal() != null ? contractorDto.getTotal() : 0.0;
    double contractorPaidAmount = contractorDto.getContractorPaidAmount() != null ? contractorDto.getContractorPaidAmount() : 0.0;
    double remainingAmount = total - contractorPaidAmount;

    Contractor contractor = new Contractor();
    contractor.setContractorName(contractorDto.getContractorName());
    contractor.setSideName(contractorDto.getSideName());
    contractor.setType(contractorDto.getType());
    contractor.setTotal(total);
    contractor.setContractorPaidAmount(contractorPaidAmount);
    contractor.setReamingAmount(remainingAmount);
    contractor.setAddedOn(contractorDto.getAddedOn());
    contractor.setProject(project);

    contractor = contractorRepository.save(contractor);

    if (contractorPaidAmount > 0) {
        ContractorInstallment installment = new ContractorInstallment();
        installment.setContractor(contractor);
        installment.setAmount(contractorPaidAmount);
        installment.setContractorPayDate(LocalDate.now());
        installment.setContractorPayStatus(InstallmentStatus.UPI);
        contractorInstallmentRepository.save(installment);
    }

    // Reload the contractor to get installments
    Contractor saved = contractorRepository.findById(contractor.getId())
            .orElseThrow(() -> new ResourceNotFoundException("Contractor not found"));

    return contractorHelper.mapToDto(saved);
}


    public ContractorResponseDto addContractorInstallment(Long id, List<ContractorInstallmentDto> contractorInstallments) {

        Contractor contractor = contractorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Contractor id not found"));

        List<ContractorInstallment> installments = new ArrayList<>();

        for (ContractorInstallmentDto dto : contractorInstallments) {
            ContractorInstallment installment = new ContractorInstallment();
            installment.setContractor(contractor);
            installment.setContractorPayDate(dto.getContractorPayDate());
            installment.setAmount(dto.getAmount());
            installment.setRemark(dto.getRemark());
            installment.setContractorPayStatus(dto.getContractorPayStatus());

            double amount = dto.getAmount() != null ? dto.getAmount() : 0.0;
            contractor.setContractorPaidAmount(contractor.getContractorPaidAmount() + amount);
            contractor.setReamingAmount(contractor.getReamingAmount() - amount);

            installments.add(installment);
        }

        contractor.getContractorInstallments().addAll(installments);
        contractorInstallmentRepository.saveAll(installments);
        contractorRepository.save(contractor);

        return contractorHelper.toContractorDto(contractor);
    }


    public ContractorResponseDto getContractorById(Long id) {
        Contractor contractor = contractorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Contractor ID " + id + " Not Found"));

        double totalPaid = contractor.getContractorInstallments().stream()
                .mapToDouble(ContractorInstallment::getAmount).sum();
        contractor.setContractorPaidAmount(totalPaid);
        contractor.setReamingAmount(contractor.getTotal() - totalPaid);
        contractorRepository.save(contractor);

        List<ContractorInstallmentDto> installmentDtos = contractor.getContractorInstallments().stream()
                .map(installment -> new ContractorInstallmentDto(
                        installment.getId(),
                        installment.getContractorPayDate(),
                        installment.getAmount(),
                        installment.getRemark(),
                        installment.getContractorPayStatus(),
                        contractor.getReamingAmount() // Adding RemainingAmount field
                ))
                .collect(Collectors.toList());


        return new ContractorResponseDto(
                contractor.getId(),
                contractor.getContractorName(),
                contractor.getSideName(),
                contractor.getType(),
                contractor.getAddedOn(),
                contractor.getTotal(),
                contractor.getContractorPaidAmount(),
                contractor.getReamingAmount(), // Fixed typo
                installmentDtos
        );
    }

    public Contractor deleteContractor(Long id) {
        Contractor contractor=contractorRepository.findById(id).orElseThrow(()->  new ResourceNotFoundException("Contractor not found with id: " + id));
        for(ContractorInstallment installment:contractor.getContractorInstallments()){
            contractorInstallmentRepository.delete(installment);
        }
        contractorRepository.deleteById(id);
        return contractor;
    }


    public ContractorInstallment getContractorInstallmentById(Long id) {
        return contractorInstallmentRepository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("Installment Id Is not found"));
    }

    public ContractorInstallment deleteContractorInstallment(Long id) {
        ContractorInstallment contractorInstallment = contractorInstallmentRepository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("Installment Id not found"));
        contractorInstallmentRepository.deleteById(id);
        return contractorInstallment;
    }

    public List<AllContractorResponseDto> getContractorByProject(Long projectId) {
        List<Contractor> contractors = contractorRepository.findByProjectId(projectId);
        return contractors.stream().map(AllContractorResponseDto::fromEntity).collect(Collectors.toList());
    }

    @Transactional
    public ContractorResponseDto updateContractorInstallmentById(
            Long installmentId,
            ContractorInstallmentDto updatedDto
    ) {
        ContractorInstallment installment = contractorInstallmentRepository.findById(installmentId)
                .orElseThrow(() -> new EntityNotFoundException("Installment not found with id: " + installmentId));

        Contractor contractor = installment.getContractor();
        if (contractor == null) {
            throw new IllegalStateException("Installment has no associated contractor.");
        }

        installment.setContractorPayDate(updatedDto.getContractorPayDate());
        installment.setAmount(updatedDto.getAmount());
        installment.setRemark(updatedDto.getRemark());
        installment.setContractorPayStatus(updatedDto.getContractorPayStatus());

        contractorInstallmentRepository.save(installment);

        double newPaidAmount = contractor.getContractorInstallments()
                .stream()
                .mapToDouble(i -> i.getAmount() != null ? i.getAmount() : 0.0)
                .sum();

        contractor.setContractorPaidAmount(newPaidAmount);
        contractor.setReamingAmount(contractor.getTotal() - newPaidAmount);

        contractorRepository.save(contractor);

        return contractorHelper.toContractorDto(contractor);
    }

}
