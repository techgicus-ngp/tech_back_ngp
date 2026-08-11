package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.EngineerPaymentRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EngineerPaymentRecordRepository extends JpaRepository<EngineerPaymentRecord,Long> {
   boolean existsByEngineerIdAndPaymentMonthAndPaymentYear(Long engineerId,int month,int year);


   @Query("SELECT p FROM EngineerPaymentRecord p " +
           "JOIN FETCH p.engineer " +
           "WHERE p.paymentMonth = :month AND p.paymentYear = :year")
   List<EngineerPaymentRecord> findByPaymentMonthAndPaymentYearWithEngineer(
           Integer month, Integer year);
}
