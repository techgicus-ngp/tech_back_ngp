package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.Entity.AttendanceSession;
import com.nagpurproperty.NagpurProperty.Entity.Department;
import com.nagpurproperty.NagpurProperty.Repository.AttendanceSessionRepository;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmployeeAttendanceSessionService {

    private final AttendanceSessionRepository attendanceSessionRepository;

    public AttendanceSession findOrCreateSession(
            LocalDate date,
            Department department) {

        // STEP 1
        Optional<AttendanceSession> existing =
                attendanceSessionRepository
                        .findByAttendanceDateAndDepartment_DepartmentId(
                                date,
                                department.getDepartmentId());

        if (existing.isPresent()) {
            return existing.get();
        }

        // STEP 2
        try {

            return createNewSession(date, department);

        } catch (DataIntegrityViolationException e) {

            log.warn("Race condition while creating session");

            // STEP 3
            return fetchExistingSession(date,
                    department.getDepartmentId());
        }
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public AttendanceSession createNewSession(
            LocalDate date,
            Department department) {

        AttendanceSession session = new AttendanceSession();

        session.setAttendanceDate(date);
        session.setDepartment(department);
        session.setCreatedAt(LocalDateTime.now());
        session.setUpdatedAt(LocalDateTime.now());

        return attendanceSessionRepository.saveAndFlush(session);
    }

    @Transactional(readOnly = true)
    public AttendanceSession fetchExistingSession(
            LocalDate date,
            Long departmentId) {

        for (int i = 0; i < 5; i++) {

            Optional<AttendanceSession> existing =
                    attendanceSessionRepository
                            .findByAttendanceDateAndDepartment_DepartmentId(
                                    date,
                                    departmentId);

            if (existing.isPresent()) {
                return existing.get();
            }

            try {
                Thread.sleep((i+1)*25L);
            } catch (InterruptedException ignored) {
            }
        }

        throw new RuntimeException(
                "Unable to fetch session after retries");
    }
}