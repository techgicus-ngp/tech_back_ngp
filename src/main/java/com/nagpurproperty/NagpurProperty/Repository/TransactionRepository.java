package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.Party;
import com.nagpurproperty.NagpurProperty.Entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction,Long> {

    List<Transaction> findAllByPartyAndTransactionDateBetween(Party party, LocalDate startingDate,LocalDate endingDate);


    @Query("SELECT t FROM Transaction t JOIN t.party p JOIN p.company c WHERE c.companyId  =:companyId AND " +
            "t.transactionDate >= :startingDate AND t.transactionDate <= :endingDate")
    List<Transaction> findAllByCompanyIdAndTransactionDateBetween(@Param("companyId") Long companyId,
                                                       @Param("startingDate") LocalDate startingDate,
                                                       @Param("endingDate")   LocalDate endingDate);
}