package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.MaterialPayment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MaterialPaymentRepository extends JpaRepository<MaterialPayment, Long> {
    List<MaterialPayment> findByMaterialAccount_MaterialAccountId(Long accountId);
}
