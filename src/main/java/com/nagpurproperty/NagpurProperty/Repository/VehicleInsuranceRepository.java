package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.VehicleInsurance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VehicleInsuranceRepository extends JpaRepository<VehicleInsurance,Long> {
    List<VehicleInsurance> findByMachine_IdOrderByEndDateDesc(Long machineId);
}
