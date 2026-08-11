package com.nagpurproperty.NagpurProperty.Repository;


import com.nagpurproperty.NagpurProperty.DTO.EnginnerAttendanceDto.MonthlyAttendanceReportDto;
import com.nagpurproperty.NagpurProperty.Entity.Engineer;
import com.nagpurproperty.NagpurProperty.Entity.EngineerAttendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface EngineerAttendanceRepository extends JpaRepository<EngineerAttendance, Long> {
    // Check duplicate check-in
    boolean existsByEngineerAndAttendanceDate(Engineer engineer, LocalDate date);

    // Fetch last N days locations for FAMILIAR/SUSPICIOUS check
    @Query("""
    SELECT a.checkInLatitude, a.checkInLongitude 
    FROM EngineerAttendance a
    WHERE a.engineer.id = :engineerId
      AND a.attendanceDate >= :cutoff
           AND a.attendanceDate >= :cutoff
                    AND a.checkInLatitude IS NOT NULL
                    AND a.checkInLongitude IS NOT NULL
                  ORDER BY a.attendanceDate DESC
    """)
    List<double[]> findLocationHistory(@Param("engineerId") Long engineerId,
                                       @Param("cutoff") LocalDate cutoff);

    // ── Fetch today's record for check-out ──
    Optional<EngineerAttendance> findByEngineer_IdAndAttendanceDate(Long engineerId, LocalDate date);

    // ── Monthly attendance records ──
    @Query("""
        SELECT a FROM EngineerAttendance a      
        WHERE a.engineer.id = :engineerId
          AND MONTH(a.attendanceDate) = :month
          AND YEAR(a.attendanceDate) = :year
        ORDER BY a.attendanceDate ASC
        """)
    List<EngineerAttendance> findByEngineerIdAndMonthAndYear(
            @Param("engineerId") Long engineerId,
            @Param("month") int month,
            @Param("year") int year
    );

    // ── Earliest attendance date per engineer ──
    @Query("""
        SELECT MIN(a.attendanceDate) FROM EngineerAttendance a
        WHERE a.engineer.id = :engineerId
        """)
    Optional<LocalDate> findEarliestAttendanceDate(@Param("engineerId") Long engineerId);

    // ── Global earliest attendance date across all engineers ──
    @Query("SELECT MIN(a.attendanceDate) FROM EngineerAttendance a")
    Optional<LocalDate> findGlobalEarliestAttendanceDate();


    List<EngineerAttendance> findAllByAttendanceDate(LocalDate date);

    @Query("""
          SELECT new com.nagpurproperty.NagpurProperty.DTO.EnginnerAttendanceDto.MonthlyAttendanceReportDto
                    (
                         e.id AS    engineerId,
                         e.name AS  engineerName,
                         e.phoneNumber As   engineerPhNo,
                          SUM(CASE WHEN a.attendanceStatus = 'PRESENT' THEN 1 ELSE 0 END) as presentDays,
                          SUM(CASE WHEN a.attendanceStatus = 'ABSENT' THEN 1 ELSE 0 END) as absentDays,                            
                          SUM(CASE WHEN a.attendanceStatus = 'HALF_DAY' THEN 1 ELSE 0 END) as halfDays,                            
                          SUM(CASE WHEN a.attendanceStatus = 'LATE' THEN 1 ELSE 0 END) as lateDays                           
                              )
                     FROM EngineerAttendance a
                    Join a.engineer e
                    WHERE YEAR(a.attendanceDate) =:year
                    AND MONTH(a.attendanceDate) = :month   
                    GROUP BY e.id,e.name,e.phoneNumber       
          """)
    List<MonthlyAttendanceReportDto> getMonthAttendanceReport(@Param("month")int month, @Param("year")int year);

    Optional<EngineerAttendance> findByEngineerAndAttendanceDate(Engineer engineer,LocalDate date);

    // Simple Spring Data JPA — no custom query needed
    List<EngineerAttendance> findByAttendanceDateAndCheckOutTimeIsNull(LocalDate attendanceDate);

//    List<EngineerAttendance> findAllByEngineerAttendanceSession(EngineerAttendanceSession session);
//
//    List<EngineerAttendance> findAllByEngineerAttendanceSession_EngineerAttendanceSessionId(Long sessionId);
//
//    // Count present days for a given engineer in a given month (for payment calculation)
//    // PRESENT counts as 1 full day, HALF_DAY counts as 0.5 — handled in service logic
//    @Query("SELECT ea FROM EngineerAttendance ea " +
//            "JOIN ea.engineerAttendanceSession eas " +
//            "WHERE ea.engineer.id = :engineerId " +
//            "AND eas.attendanceDate >= :startDate " +
//            "AND eas.attendanceDate < :endDate")
//    List<EngineerAttendance> findAllByEngineerIdAndMonth(
//            @Param("engineerId") Long engineerId,
//            @Param("startDate") LocalDate startDate,
//            @Param("endDate") LocalDate endDate);
}
