package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.ContractorInstallment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContractorInstallmentRepository extends JpaRepository<ContractorInstallment,Long> {

    List<ContractorInstallment> findByContractorId(Long id);
}