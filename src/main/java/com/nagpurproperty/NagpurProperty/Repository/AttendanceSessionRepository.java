package com.nagpurproperty.NagpurProperty.Repository;


import com.nagpurproperty.NagpurProperty.Entity.AttendanceSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface AttendanceSessionRepository extends JpaRepository<AttendanceSession,Long> {

    Optional<AttendanceSession> findByAttendanceDateAndDepartment_DepartmentId(LocalDate attendanceDate,Long departmentId);

    long countByAttendanceDateAndDepartment_DepartmentId(
            LocalDate attendanceDate,
            Long departmentId
    );
}