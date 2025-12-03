package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.MachineEmi;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MachineEmiRepository extends JpaRepository<MachineEmi,Long> {
    List<MachineEmi> findByMachineId(Long machineId);
}
