package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.LandTransaction;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TransactionMadeBy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface LandTransactionRepository extends JpaRepository<LandTransaction,Long> {
//    List<LandTransaction> findAllByPartnerLandId(Long landId);

    @Query("SELECT lt FROM LandTransaction lt JOIN lt.partner p JOIN p.lands l WHERE l.id = :landId")
    List<LandTransaction> findAllByPartnerLandId(@Param("landId") Long landId);

    List<LandTransaction> findAllByPerson_Id(Long id);


    @Query("SELECT lt FROM LandTransaction lt WHERE lt.land.id = :landId AND lt.partner IS NOT NULL")
    List<LandTransaction> findAllPartnerTransactionsByLandId(@Param("landId") Long landId);


    List<LandTransaction> findByNextPaymentDateForPartnerIn(List<LocalDate> targetDate);

    // find lantransaction which next payment is equal to today or ,
    // greather than 1, 2, 3, 5,7 than today date..
    @Query("""
    SELECT t
    FROM LandTransaction t
    WHERE DATEDIFF(t.nextPaymentDateForPartner, :today) IN (0, 1, 2, 3, 5, 7)
""")
    List<LandTransaction> findPaymentsDueIn(@Param("today") LocalDate today);
}