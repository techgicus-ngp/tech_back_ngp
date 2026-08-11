package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.DTO.welfareDto.WelfareSummaryResponse;
import com.nagpurproperty.NagpurProperty.Entity.Engineer;
import com.nagpurproperty.NagpurProperty.Entity.WelfareTransaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface WelfareTransactionRepository extends JpaRepository<WelfareTransaction,Long> {

    Page<WelfareTransaction> findByEngineerOrderByTransactionDateDescIdDesc(
            Engineer engineer,
            Pageable pageable);


    @Query("""
     SELECT COALESCE(SUM(t.amount),0) FROM  WelfareTransaction t
          WHERE t.engineer.id = :engineerId
          AND t.transactionType IN (com.nagpurproperty.NagpurProperty.Entity.WelfareTransaction.TransactionType.CREDIT,     
          com.nagpurproperty.NagpurProperty.Entity.WelfareTransaction.TransactionType.OPENING_BALANCE
               )    
     """)
    BigDecimal getTotalCredits(@Param("engineerId") Long engineerId);

    @Query("""
       SELECT COALESCE(SUM(w.amount),0)
       FROM WelfareTransaction w
       WHERE w.engineer.id = :engineerId
       AND w.transactionType =
            com.nagpurproperty.NagpurProperty.Entity.WelfareTransaction.TransactionType.WITHDRAWAL
       """)
    BigDecimal getTotalWithdrawals(@Param("engineerId") Long engineerId);

    @Query("""
    SELECT COUNT(w)
    FROM WelfareTransaction w
    WHERE w.engineer.id = :engineerId
      AND w.transactionType <> 'OPENING_BALANCE'
""")
    long countNonOpeningTransactions(@Param("engineerId") Long engineerId);


    Optional<WelfareTransaction> findByEngineer_IdAndTransactionType(Long engineerId,WelfareTransaction.TransactionType type);


    @Query("""
SELECT new com.nagpurproperty.NagpurProperty.DTO.welfareDto.WelfareSummaryResponse(
    e.id,
    e.name,
    e.welfareBalance,
    COALESCE(SUM(
        CASE
            WHEN wt.transactionType IN ('OPENING_BALANCE','CREDIT')
            THEN wt.amount
            ELSE 0
        END
    ),0),
    COALESCE(SUM(
        CASE
            WHEN wt.transactionType = 'WITHDRAWAL'
            THEN wt.amount
            ELSE 0
        END
    ),0)
)
FROM Engineer e
LEFT JOIN WelfareTransaction wt
    ON wt.engineer.id = e.id
GROUP BY e.id,e.name,e.welfareBalance
ORDER BY e.name
""")
    List<WelfareSummaryResponse> getEngineerWelfareSummary();
}
