package com.nagpurproperty.NagpurProperty.Repository;

// EngineerAttendanceSessionRepository.java


import com.nagpurproperty.NagpurProperty.Entity.EngineerAttendanceSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface EngineerAttendanceSessionRepository extends JpaRepository<EngineerAttendanceSession, Long> {

    Optional<EngineerAttendanceSession> findByAttendanceDate(LocalDate date);
}
