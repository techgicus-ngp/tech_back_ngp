package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.Engineer;
import com.nagpurproperty.NagpurProperty.Entity.EngineerAdvanceRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface EngineerAdvanceRequestRepository extends JpaRepository<EngineerAdvanceRequest,Long> {

    Page<EngineerAdvanceRequest> findAllByEngineerOrderByCreatedAtDesc(Engineer engineer, Pageable pageable);

    Page<EngineerAdvanceRequest> findAllByAdvanceStatusOrderByCreatedAtDesc(EngineerAdvanceRequest.AdvanceStatus advanceStatus, Pageable pageable);


    @Query("""
     Select a from EngineerAdvanceRequest a
     Join Fetch a.engineer e
      WHERE (:engineerId IS NULL OR a.engineer.id = :engineerId)
      AND (:status IS NULL OR a.advanceStatus = :status)
     AND (:fromDate IS NULL OR a.requestDate >= :fromDate)
     AND (:toDate IS NULL OR a.requestDate <= :toDate)   
    ORDER BY a.createdAt DESC         
     """)
    Page<EngineerAdvanceRequest> findAllWithFilter(@Param("engineerId")Long engineerId,
                                                   @Param("status")EngineerAdvanceRequest.AdvanceStatus status,
                                                   @Param("fromDate")LocalDate fromDate,
                                                   @Param("toDate")LocalDate toDate,
                                                   Pageable pageable);



    @Query("""
    SELECT COALESCE(SUM(a.pendingRecoveryAmount), 0)
    FROM EngineerAdvanceRequest a
    WHERE a.engineer.id = :engineerId
      AND a.advanceStatus IN (
          com.nagpurproperty.NagpurProperty.Entity.EngineerAdvanceRequest.AdvanceStatus.APPROVED,
         com.nagpurproperty.NagpurProperty.Entity.EngineerAdvanceRequest.AdvanceStatus.PARTIALLY_RECOVERED
      )
      AND a.pendingRecoveryAmount > 0
""")
    Optional<BigDecimal> findPendingAdvanceAmount(@Param("engineerId") Long engineerId);

    Optional<EngineerAdvanceRequest> findFirstByEngineerAndAdvanceStatusIn(
            Engineer engineer,
            List<EngineerAdvanceRequest.AdvanceStatus> statuses);

    // Oldest first — for recovery distribution
    List<EngineerAdvanceRequest> findAllByEngineerAndAdvanceStatusInOrderByCreatedAtAsc(
            Engineer engineer,
            List<EngineerAdvanceRequest.AdvanceStatus> statuses);

    // Sum all active advances
    List<EngineerAdvanceRequest> findAllByEngineerAndAdvanceStatusIn(
            Engineer engineer,
            List<EngineerAdvanceRequest.AdvanceStatus> statuses);
}
