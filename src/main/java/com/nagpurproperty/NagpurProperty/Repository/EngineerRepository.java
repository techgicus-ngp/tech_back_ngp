package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.Accountant;
import com.nagpurproperty.NagpurProperty.Entity.Engineer;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeStatus;
import io.micrometer.observation.ObservationFilter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface EngineerRepository extends JpaRepository<Engineer,Long> {


    Optional<Engineer> findByEmail(String email);

//    @Query(value = "SELECT COUNT(*) > 0 FROM USER_ROLE WHERE USER_ID = :email", nativeQuery = true)
//    Long existsByUserEmailInUserRole(@Param("email") String email);

    @Query(value = "SELECT COUNT(*) FROM user_role WHERE user_id = :email", nativeQuery = true)
    int existsByUserEmailInUserRole(@Param("email") String email);

    Optional<Engineer> findByResetToken(String resetToken);

    List<Engineer> findAllByEngineerStatus(EmployeeStatus status);

    List<Engineer> findAllByEngineerStatusAndDateOfJoiningLessThanEqual(
            EmployeeStatus status, LocalDate date);

    @Query("SELECT e FROM Engineer e WHERE e.engineerStatus = :status " +
            "AND e.dateOfJoining <= :date " +
            "AND (e.lastWorkingDate IS NULL OR e.lastWorkingDate >= :date)")
    List<Engineer> findAllEligibleEngineersForAttendance(
            @Param("status") EmployeeStatus status,
            @Param("date") LocalDate date);

    // Add this to EngineerRepository.java

    @Query("SELECT e FROM Engineer e WHERE " +
            " e.dateOfJoining < :monthEnd " +
            "AND (e.lastWorkingDate IS NULL OR e.lastWorkingDate >= :monthStart)")
    List<Engineer> findAllEngineersActiveInMonth(
            @Param("monthStart") LocalDate monthStart,
            @Param("monthEnd")   LocalDate monthEnd);


    Optional<Engineer> findByName(String name);
}
