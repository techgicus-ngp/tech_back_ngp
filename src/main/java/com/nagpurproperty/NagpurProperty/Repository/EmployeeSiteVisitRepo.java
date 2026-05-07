package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.EmployeeSiteVist;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeSiteVisitRepo extends JpaRepository<EmployeeSiteVist, Long> {

    List<EmployeeSiteVist> findByEmployeeRegisterEmployeeId(Long employeeId);

}