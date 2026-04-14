package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.MachineDailyUsage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface MachineDailyUsageRepository extends JpaRepository<MachineDailyUsage,Long> {




//    @Query("""
//        SELECT COALESCE(SUM(u.kmRun), 0)
//        FROM MachineDailyUsage u
//        WHERE u.machine.id = :machineId
//    """)
//    Double getTotalKm(@Param("machineId") Long machineId);
//
//    @Query("""
//        SELECT COALESCE(SUM(u.hoursWorked), 0)
//        FROM MachineDailyUsage u
//        WHERE u.machine.id = :machineId
//    """)
//    Double getTotalHours(@Param("machineId") Long machineId);


    @Query("""
    SELECT COALESCE(SUM(u.useReading), 0)
    FROM MachineDailyUsage u
    WHERE u.vehicleId = :vehicleId
""")
    Double getTotalUsage(@Param("vehicleId") Long vehicleId);

    Optional<MachineDailyUsage> findTopByVehicleIdOrderByDateDesc(Long vehicleId);

    List<MachineDailyUsage> findByVehicleId(Long vehicleId);

    @Query("""
    SELECT COALESCE(SUM(u.todayWorkingHr - u.preWorkingHr), 0)
    FROM MachineDailyUsage u
    WHERE u.vehicleId = :vehicleId
""")
    Double getTotalWorkingHours(@Param("vehicleId") Long vehicleId);
}
