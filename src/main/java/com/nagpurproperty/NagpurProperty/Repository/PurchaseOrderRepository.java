package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.PurchaseOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PurchaseOrderRepository extends JpaRepository<PurchaseOrder, Long> {
//
//    @Query("SELECT COUNT(p) FROM PurchaseOrder p WHERE FUNCTION('YEAR', p.todayDate) = :year AND FUNCTION('MONTH', p.todayDate) = :month")
//    long countByYearAndMonth(@Param("year") int year, @Param("month") int month);


    Optional<PurchaseOrder> findByPoNumber(String poNumber);

    List<PurchaseOrder> findBySupplierName(String supplierName);

    List<PurchaseOrder> findBySiteName(String siteName);

    @Query("SELECT MAX(p.poNumber) FROM PurchaseOrder p WHERE FUNCTION('YEAR', p.todayDate) = :year AND FUNCTION('MONTH', p.todayDate) = :month")
    String findMaxPoNumberForMonth(@Param("year") int year, @Param("month") int month);

//    @Query("SELECT MAX(p.poNumber) FROM PurchaseOrder p WHERE FUNCTION('YEAR', p.todayDate) = :year AND FUNCTION('MONTH', p.todayDate) = :month")
//    String findMaxPoNumberForMonth(@Param("year") int year, @Param("month") int month);


    Optional<PurchaseOrder> findByOrderItems_Id(Long orderItemId);


}
