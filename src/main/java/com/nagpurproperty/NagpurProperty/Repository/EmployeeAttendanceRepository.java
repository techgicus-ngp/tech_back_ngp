package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.EmployeeAttendanceResponse;
import com.nagpurproperty.NagpurProperty.Entity.AttendanceSession;
import com.nagpurproperty.NagpurProperty.Entity.EmployeeAttendance;
import com.nagpurproperty.NagpurProperty.Entity.EmployeeRegister;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeAttendanceRepository extends JpaRepository<EmployeeAttendance,Long> {

    List<EmployeeAttendance> findAllByAttendanceSession(AttendanceSession attendanceSessionId);

    @Query("SELECT new com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.EmployeeAttendanceResponse(" +
            "em.employeeId, em.employeeCode, em.employeeName, em.phoneNumber, em.designation, ema.attendanceStatus) " +
            "FROM EmployeeAttendance ema " +
            "JOIN ema.employee em " +
            "WHERE ema.attendanceSession.attendanceSessionId = :attendanceSessionId")
    List<EmployeeAttendanceResponse> findAllByAttendanceSession_AttendanceSessionId(@Param("attendanceSessionId") Long attendanceSessionId);

    @Query("""
    SELECT COUNT(ea) > 0 
    FROM EmployeeAttendance ea
    WHERE ea.employee.id = :employeeId
    AND ea.attendanceSession.attendanceDate = :date
""")
    boolean existsByEmployeeIdAndDate(
            @Param("employeeId") Long employeeId,
            @Param("date") LocalDate date
    );

    @Query("""
    SELECT COUNT(ea) > 0 
    FROM EmployeeAttendance ea
    WHERE ea.employee.id = :employeeId
    AND ea.attendanceSession = :session
    AND ea.attendanceStatus IS NOT NULL
""")
    boolean existsByEmployeeIdAndSessionAndStatusNotNull(
            @Param("employeeId") Long employeeId,
            @Param("session") AttendanceSession session
    );

    Optional<EmployeeAttendance> findByEmployeeAndAttendanceSession(EmployeeRegister employee,AttendanceSession attendanceSession);

}