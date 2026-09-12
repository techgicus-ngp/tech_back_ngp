package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.WelfareWithdrawalRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface WelfareWithdrawalRequestRepository extends JpaRepository<WelfareWithdrawalRequest,Long> {

    @Query("""
     SELECT wr FROM WelfareWithdrawalRequest wr
     JOIN FETCH wr.engineer e
     WHERE wr.engineer.id = :id
     ORDER BY wr.requestDate  DESC, wr.id DESC
""")
    List<WelfareWithdrawalRequest> findAllByEngineer_Id(Long id);

    @Query("""
    SELECT w
    FROM WelfareWithdrawalRequest w
    WHERE (:engineerId IS NULL OR w.engineer.id = :engineerId)
      AND (:status IS NULL OR w.status = :status)
      AND (:fromDate IS NULL OR w.requestDate >= :fromDate)
      AND (:toDate IS NULL OR w.requestDate <= :toDate)
      ORDER BY w.requestDate  DESC, w.id DESC
""")
    Page<WelfareWithdrawalRequest> findAllByFilters(
            Long engineerId,
            LocalDate fromDate,
            LocalDate toDate,
            WelfareWithdrawalRequest.RequestStatus status,
            Pageable pageable
    );
}
