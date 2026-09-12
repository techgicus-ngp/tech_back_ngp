package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.DTO.TaskDto.EmployeeTaskSummary;
import com.nagpurproperty.NagpurProperty.Entity.EmployeeRegister;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeStatus;
import io.micrometer.observation.ObservationFilter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Repository
public interface EmployeeRegisterRepository extends JpaRepository<EmployeeRegister,Long> {
    @Query(value = "SELECT COUNT(*) > 0 FROM USER_ROLE WHERE USER_ID = :email", nativeQuery = true)
    boolean existsByUserEmailInUserRole(@Param("email") String email);
    List<EmployeeRegister> findAllByDepartment_DepartmentId(Long departmentId);

    List<EmployeeRegister> findAllByDepartment_DepartmentIdAndEmployeeStatus(Long departmentId, EmployeeStatus employeeStatus);


    List<EmployeeRegister> findAllByDepartment_DepartmentIdAndEmployeeStatusAndEmployeeIdNotIn(Long departmentId, EmployeeStatus employeeStatus, Set<Long> excludedIds);

    Optional<EmployeeRegister> findByEmployeeIdAndDepartment_DepartmentId(Long employeeId, Long departmentId);

    List<EmployeeRegister> findAllByDepartment_DepartmentIdAndEmployeeStatusAndDateOfJoiningLessThanEqual(
            Long departmentId,
            EmployeeStatus employeeStatus,
            LocalDate attendanceDate
    );

    List<EmployeeRegister> findAllByEmployeeStatus(EmployeeStatus employeeStatus);


    Optional<EmployeeRegister> findByEmailId(String email);

    Optional<EmployeeRegister> findByResetToken(String token);


     Optional<EmployeeRegister> findByEmployeeIdAndEmployeeStatus(Long id,EmployeeStatus status);

}