package com.nagpurproperty.NagpurProperty.Repository;


import com.nagpurproperty.NagpurProperty.Entity.AdvocateAssignment;
import com.nagpurproperty.NagpurProperty.Entity.AdvocateFollowUp;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.WorkStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AdvocateFollowUpRepository extends JpaRepository<AdvocateFollowUp, Long> {

    Page<AdvocateFollowUp> findAllByAssignment(AdvocateAssignment assignment, Pageable pageable);


    @Query("SELECT MAX(f.followUpDate) FROM AdvocateFollowUp f WHERE f.assignment = :advocateAssignment ")
    LocalDate findMaxFollowUpDateByAssignment(AdvocateAssignment advocateAssignment);



    @Query("""
            SELECT f FROM AdvocateFollowUp f
            WHERE f.nextFollowUpDate BETWEEN :startDate AND :endDate
            AND (:employeeId IS NULL OR f.assignment.employeeRegister.employeeId = :employeeId)
            AND (:advocateId IS NULL OR f.assignment.advocate.advocateId = :advocateId)
            """)
    Page<AdvocateFollowUp> findUpcomingFollowUps(LocalDate startDate,
                                                 LocalDate endDate,
                                                 Long employeeId,
                                                 Long advocateId,
                                                 Pageable pageable);


    @Query("""
            SELECT f FROM AdvocateFollowUp f
            WHERE f.followUpDate BETWEEN :startDate AND :endDate
            AND (:employeeId IS NULL OR f.assignment.employeeRegister.employeeId = :employeeId)
            AND (:advocateId IS NULL OR f.assignment.advocate.advocateId = :advocateId)
            AND (:status IS NULL OR f.status = :status)
            """)
    Page<AdvocateFollowUp> findPastFollowUps(LocalDate startDate,
                                             LocalDate endDate,
                                             Long employeeId,
                                             Long advocateId,
                                             WorkStatus status,
                                             Pageable pageable);



    @Query("""
            SELECT COUNT(f) FROM AdvocateFollowUp f WHERE f.assignment = :assignment
            """)
    Long countAssignmentFollowUp(AdvocateAssignment assignment);
}
