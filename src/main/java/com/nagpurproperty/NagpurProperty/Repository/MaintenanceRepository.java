package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.Maintenance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MaintenanceRepository extends JpaRepository<Maintenance, Long> {
    boolean existsByMachine_IdAndTriggerValue(Long machineId, Double triggerValue);

    List<Maintenance> findByMachine_IdOrderByTriggerValueAsc(Long machineId);



    long countByMachine_Id(Long machineId);

    List<Maintenance> findByStatus(String pending);
}
