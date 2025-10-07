package com.nagpurproperty.NagpurProperty.Repository;


import com.nagpurproperty.NagpurProperty.Entity.Department;
import com.nagpurproperty.NagpurProperty.Entity.Head;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Repository
public interface HeadRepository extends JpaRepository<Head,Long> {
    Optional<Head> findByEmailId(String emailId);

    List<Head> findAllByDepartment(Department department);


    List<Head> findAllByDepartmentAndEmployeeStatus(Department department, EmployeeStatus employeeStatus);

    List<Head> findAllByDepartmentAndEmployeeStatusAndHeadIdNotIn(Department department, EmployeeStatus employeeStatus, Set<Long> excludedIds);

    @Query(value = "SELECT COUNT(*) > 0 FROM USER_ROLE WHERE USER_ID = :email", nativeQuery = true)
    Long existsByUserEmailInUserRole(@Param("email") String email);

    List<Head> findAllByEmployeeStatus(EmployeeStatus employeeStatus);


}