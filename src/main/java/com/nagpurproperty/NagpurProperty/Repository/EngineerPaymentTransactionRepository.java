package com.nagpurproperty.NagpurProperty.Repository;



import com.nagpurproperty.NagpurProperty.Entity.EngineerPaymentTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface EngineerPaymentTransactionRepository extends JpaRepository<EngineerPaymentTransaction, Long> {

    Optional<EngineerPaymentTransaction> findByEngineer_IdAndPaymentMonth(
            Long engineerId, LocalDate paymentMonth);

    List<EngineerPaymentTransaction> findAllByEngineer_Id(Long engineerId);

    List<EngineerPaymentTransaction> findAllByPaymentMonth(LocalDate paymentMonth);
}
