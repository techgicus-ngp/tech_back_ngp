package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.EmployeeAttendanceResponse;
import com.nagpurproperty.NagpurProperty.Entity.AttendanceSession;
import com.nagpurproperty.NagpurProperty.Entity.EmployeeAttendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeAttendanceRepository extends JpaRepository<EmployeeAttendance,Long> {

    List<EmployeeAttendance> findAllByAttendanceSession(AttendanceSession attendanceSessionId);

    @Query("SELECT new com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.EmployeeAttendanceResponse(" +
            "em.employeeId, em.employeeCode, em.employeeName, em.phoneNumber, em.designation, ema.attendanceStatus) " +
            "FROM EmployeeAttendance ema " +
            "JOIN ema.employee em " +
            "WHERE ema.attendanceSession.attendanceSessionId = :attendanceSessionId")
    List<EmployeeAttendanceResponse> findAllByAttendanceSession_AttendanceSessionId(@Param("attendanceSessionId") Long attendanceSessionId);

}