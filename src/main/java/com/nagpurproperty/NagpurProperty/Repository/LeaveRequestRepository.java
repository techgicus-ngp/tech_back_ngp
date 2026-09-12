package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.LeaveRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {

    // All leave requests by engineer
    Page<LeaveRequest> findByEngineer_IdOrderByCreatedAtDesc(Long engineerId, Pageable pageable);

    // All pending requests — for admin/super engineer
    List<LeaveRequest> findByLeaveStatusOrderByCreatedAtAsc(LeaveRequest.LeaveStatus status);

    // Check if engineer already has a leave request for overlapping dates
    @Query("""
        SELECT COUNT(l) > 0 FROM LeaveRequest l
        WHERE l.engineer.id = :engineerId
          AND l.leaveStatus != 'REJECTED'
          AND (l.fromDate <= :toDate AND l.toDate >= :fromDate)
        """)
    boolean existsOverlappingLeave(
            @Param("engineerId") Long engineerId,
            @Param("fromDate") LocalDate fromDate,
            @Param("toDate") LocalDate toDate
    );

    // All leave requests for admin — with optional status filter
    @Query("""
        SELECT l FROM LeaveRequest l
        JOIN FETCH l.engineer
        WHERE (:status IS NULL OR l.leaveStatus = :status)
        ORDER BY l.createdAt DESC
        """)
    Page<LeaveRequest> findAllWithFilter(
            @Param("status") LeaveRequest.LeaveStatus status,
            Pageable pageable
    );

    // Count approved leaves for engineer in a specific month/year
    @Query("""
    SELECT COALESCE(SUM(l.totalDays), 0) FROM LeaveRequest l
    WHERE l.engineer.id = :engineerId
      AND l.leaveStatus = 'APPROVED'
      AND MONTH(l.fromDate) = :month
      AND YEAR(l.fromDate) = :year
    """)
    Long countApprovedLeaveDaysInMonth(
            @Param("engineerId") Long engineerId,
            @Param("month") int month,
            @Param("year") int year
    );

    // All approved leaves for engineer in a specific month/year
    @Query("""
    SELECT l FROM LeaveRequest l
    WHERE l.engineer.id = :engineerId
      AND l.leaveStatus = 'APPROVED'
      AND MONTH(l.fromDate) = :month
      AND YEAR(l.fromDate) = :year
    ORDER BY l.fromDate ASC
    """)
    List<LeaveRequest> findApprovedLeavesInMonth(
            @Param("engineerId") Long engineerId,
            @Param("month") int month,
            @Param("year") int year
    );
    // Fetch all past PENDING leaves — for auto cancellation
    @Query("""
    SELECT l FROM LeaveRequest l
    WHERE l.leaveStatus = 'PENDING'
      AND l.toDate < :today
    """)
    List<LeaveRequest> findPastPendingLeaves(@Param("today") LocalDate today);


    @Query("""
    SELECT l FROM LeaveRequest l
    JOIN FETCH l.engineer
    WHERE (:engineerId IS NULL OR l.engineer.id = :engineerId)
      AND (:status IS NULL OR l.leaveStatus = :status)
      AND MONTH(l.fromDate) = :month
      AND YEAR(l.fromDate) = :year
    ORDER BY l.createdAt DESC
    """)
    Page<LeaveRequest> findAllWithFilters(
            @Param("engineerId") Long engineerId,
            @Param("status") LeaveRequest.LeaveStatus status,
            @Param("month") int month,
            @Param("year") int year,
            Pageable pageable
    );

}
