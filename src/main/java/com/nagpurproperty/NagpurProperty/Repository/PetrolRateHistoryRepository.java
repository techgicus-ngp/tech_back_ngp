package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.PetrolRateHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;


@Repository
public interface PetrolRateHistoryRepository
        extends JpaRepository<PetrolRateHistory, Long> {

    // Get currently active rate (effectiveTo is null)
    Optional<PetrolRateHistory> findByEffectiveToIsNull();

    // Get rate that was active on a specific date
    @Query("""
        SELECT p FROM PetrolRateHistory p
        WHERE p.effectiveFrom <= :date
        AND (p.effectiveTo IS NULL OR p.effectiveTo >= :date)
        """)
    Optional<PetrolRateHistory> findRateByDate(@Param("date") LocalDate date);

    // Get all history ordered by date
    List<PetrolRateHistory> findAllByOrderByEffectiveFromDesc();
}
