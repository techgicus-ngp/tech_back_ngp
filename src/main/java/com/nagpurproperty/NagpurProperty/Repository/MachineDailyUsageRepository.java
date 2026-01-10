package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.MachineDailyUsage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MachineDailyUsageRepository extends JpaRepository<MachineDailyUsage,Long> {
    List<MachineDailyUsage> findByMachine_IdOrderByDateDesc(Long machineId);

    @Query("""
        SELECT COALESCE(SUM(u.kmRun), 0)
        FROM MachineDailyUsage u
        WHERE u.machine.id = :machineId
    """)
    Double getTotalKm(@Param("machineId") Long machineId);

    @Query("""
        SELECT COALESCE(SUM(u.hoursWorked), 0)
        FROM MachineDailyUsage u
        WHERE u.machine.id = :machineId
    """)
    Double getTotalHours(@Param("machineId") Long machineId);}
