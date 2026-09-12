package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.Accountant;
import com.nagpurproperty.NagpurProperty.Entity.Employee;
import com.nagpurproperty.NagpurProperty.Entity.EmployeeRegister;
import com.nagpurproperty.NagpurProperty.Entity.Engineer;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<EmployeeRegister,Long> {
    Optional<EmployeeRegister> findByEmailId(String email);

    Optional<EmployeeRegister> findByResetToken(String token);
    List<EmployeeRegister> findAllByDepartment_DepartmentId(Long departmentId);

    List<EmployeeRegister> findAllByDepartment_DepartmentIdAndEmployeeStatus(Long departmentId, EmployeeStatus employeeStatus);

    Optional<EmployeeRegister> findByEmployeeIdAndDepartment_DepartmentId(Long employeeId, Long departmentId);
    List<EmployeeRegister> findAllByDepartment_DepartmentIdAndEmployeeStatusAndDateOfJoiningLessThanEqual(Long departmentId, EmployeeStatus employeeStatus, LocalDate attendanceDate);


//    @Query("SELECT e FROM EmployeeRegister e WHERE e.employeeStatus = :status " +
//            "AND e.dateOfJoining <= :date " +
//            "AND (e.lastWorkingDate IS NULL OR e.lastWorkingDate >= :date)")
//    List<EmployeeRegister> findAllEligibleEngineersForAttendance(
//            @Param("status") EmployeeStatus status,
//            @Param("date") LocalDate date);
}
