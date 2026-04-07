package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.Holiday;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface HolidayRepository extends JpaRepository<Holiday,Long> {
    List<Holiday> findByDateBetween(LocalDate startDate, LocalDate endDate);

    // NEW — fetch all holidays in a date range for calendar building
    List<Holiday> findAllByDateBetween(LocalDate startDate, LocalDate endDate);

    Boolean existsByDate(LocalDate date);
}