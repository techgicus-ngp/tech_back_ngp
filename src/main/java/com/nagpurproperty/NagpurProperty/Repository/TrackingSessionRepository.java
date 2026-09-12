package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.TrackingSession;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TrackingSessionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface TrackingSessionRepository extends JpaRepository<TrackingSession,Long> {

    Optional<TrackingSession> findByEmployee_EmployeeIdAndDate(Long employeeId, LocalDate date);

    List<TrackingSession> findByStatus(TrackingSessionStatus status);

    @Query("SELECT s FROM TrackingSession s WHERE s.status = :status AND s.date = :date")
    List<TrackingSession> findByStatusAndDate(TrackingSessionStatus status, LocalDate date);

    Optional<TrackingSession> findByEmployee_EmployeeIdAndStatusAndDate(Long employeeId, TrackingSessionStatus status, LocalDate date);

    Optional<TrackingSession>
    findTopByEmployee_EmployeeIdAndStatusOrderByStartTimeDesc(
            Long employeeId,
            TrackingSessionStatus status);

}
