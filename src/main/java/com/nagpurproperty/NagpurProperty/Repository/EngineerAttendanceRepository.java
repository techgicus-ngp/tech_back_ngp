package com.nagpurproperty.NagpurProperty.Repository;


import com.nagpurproperty.NagpurProperty.Entity.EngineerAttendance;
import com.nagpurproperty.NagpurProperty.Entity.EngineerAttendanceSession;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.AttendanceStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface EngineerAttendanceRepository extends JpaRepository<EngineerAttendance, Long> {

    List<EngineerAttendance> findAllByEngineerAttendanceSession(EngineerAttendanceSession session);

    List<EngineerAttendance> findAllByEngineerAttendanceSession_EngineerAttendanceSessionId(Long sessionId);

    // Count present days for a given engineer in a given month (for payment calculation)
    // PRESENT counts as 1 full day, HALF_DAY counts as 0.5 — handled in service logic
    @Query("SELECT ea FROM EngineerAttendance ea " +
            "JOIN ea.engineerAttendanceSession eas " +
            "WHERE ea.engineer.id = :engineerId " +
            "AND eas.attendanceDate >= :startDate " +
            "AND eas.attendanceDate < :endDate")
    List<EngineerAttendance> findAllByEngineerIdAndMonth(
            @Param("engineerId") Long engineerId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate);
}
