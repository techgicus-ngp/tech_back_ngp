package com.nagpurproperty.NagpurProperty.Repository;


import com.nagpurproperty.NagpurProperty.Entity.Advocate;
import com.nagpurproperty.NagpurProperty.Entity.AdvocateAssignment;
import com.nagpurproperty.NagpurProperty.Entity.EmployeeRegister;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.WorkStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdvocateAssignmentRepository extends JpaRepository<AdvocateAssignment,Long> {


    Page<AdvocateAssignment> findAll(Pageable pageable);

    Page<AdvocateAssignment> findAllByStatus(WorkStatus status,Pageable pageable);

     Page<AdvocateAssignment> findAllByEmployeeRegister(EmployeeRegister employeeRegister,Pageable pageable);

     Page<AdvocateAssignment> findAllByEmployeeRegisterAndStatus(EmployeeRegister employeeRegister, WorkStatus status,Pageable pageable);

     Page<AdvocateAssignment> findAllByAdvocate(Advocate advocate,Pageable pageable);

    Page<AdvocateAssignment> findAllByAdvocateAndStatus(Advocate advocate, WorkStatus status,Pageable pageable);

    Page<AdvocateAssignment> findAllByEmployeeRegisterAndAdvocate(EmployeeRegister employeeRegister, Advocate advocate,Pageable pageable);

    Page<AdvocateAssignment> findAllByEmployeeRegisterAndAdvocateAndStatus(EmployeeRegister employeeRegister, Advocate advocate, WorkStatus status,Pageable pageable);

}
