package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.AttendanceMarkResponse;
import com.nagpurproperty.NagpurProperty.Entity.AttendanceSession;
import com.nagpurproperty.NagpurProperty.Entity.EmployeeAttendance;
import com.nagpurproperty.NagpurProperty.Entity.EmployeeRegister;
import com.nagpurproperty.NagpurProperty.Entity.TrackingSession;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.AttendanceStatus;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TrackingSessionStatus;
import com.nagpurproperty.NagpurProperty.Exception.DuplicateRecordException;
import com.nagpurproperty.NagpurProperty.Repository.EmployeeAttendanceRepository;
import com.nagpurproperty.NagpurProperty.Repository.TrackingSessionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmployeeAttendanceMarkingService {

    private final EmployeeAttendanceRepository employeeAttendanceRepository;
    private final TrackingSessionRepository trackingSessionRepository;

    @Transactional
    public AttendanceMarkResponse markAttendance(
            EmployeeRegister employee,
            AttendanceSession session,
            AttendanceStatus attendanceStatus
    ) {

        try{
            EmployeeAttendance attendance =
                    employeeAttendanceRepository
                            .findByEmployeeAndAttendanceSession(employee, session)
                            .orElseGet(() -> {

                                EmployeeAttendance newAttendance =
                                        new EmployeeAttendance();

                                newAttendance.setEmployee(employee);
                                newAttendance.setAttendanceSession(session);

                                return newAttendance;
                            });
            // already marked
            if (attendance.getAttendanceStatus() != null) {

                throw new DuplicateRecordException(
                        "You have already marked attendance today."
                );
            }

            attendance.setAttendanceStatus(attendanceStatus);

            EmployeeAttendance saved =
                    employeeAttendanceRepository.saveAndFlush(attendance);

            if (attendanceStatus == AttendanceStatus.PRESENT) {

                TrackingSession trackingSession = new TrackingSession();

                trackingSession.setEmployee(employee);
                trackingSession.setEmployeeAttendance(saved);
                trackingSession.setDate(LocalDate.now());
                trackingSession.setStartTime(LocalDateTime.now());
                trackingSession.setStatus(TrackingSessionStatus.ACTIVE);
                trackingSession.setTotalDistanceKm(0.0);
                trackingSession.setPointCount(0);

                trackingSessionRepository.save(trackingSession);

                log.info(
                        "Employee {} marked PRESENT",
                        employee.getEmployeeId()
                );

                return new AttendanceMarkResponse(
                        saved.getEmployeeAttendanceId(),
                        trackingSession.getId(),
                        attendanceStatus.name(),
                        "Attendance marked successfully"
                );
            }

            return new AttendanceMarkResponse(
                    saved.getEmployeeAttendanceId(),
                    null,
                    attendanceStatus.name(),
                    "Attendance marked successfully"
            );

        } catch (DataIntegrityViolationException e) {

            throw new DuplicateRecordException(
                    "You have already marked attendance today."
            );
        }
    }
}

//@Service
//@RequiredArgsConstructor
//@Slf4j
//public class EmployeeAttendanceMarkingService {
//
//    private final EmployeeAttendanceRepository employeeAttendanceRepository;
//    private final TrackingSessionRepository trackingSessionRepository;
//
//    @Transactional
//    public AttendanceMarkResponse markAttendance(
//            EmployeeRegister employee,
//            AttendanceSession session,
//            AttendanceStatus attendanceStatus) {
//
//        boolean alreadyMarked = employeeAttendanceRepository
//                .existsByEmployeeIdAndSessionAndStatusNotNull(
//                        employee.getEmployeeId(), session);
//
//        if (alreadyMarked) {
//            throw new DuplicateRecordException(
//                    "You have already marked your attendance for today.");
//        }
//
//        EmployeeAttendance attendance = new EmployeeAttendance();
//        attendance.setEmployee(employee);
//        attendance.setAttendanceSession(session);
//        attendance.setAttendanceStatus(attendanceStatus);
//
//        try {
//            EmployeeAttendance saved = employeeAttendanceRepository.saveAndFlush(attendance);
//
//            if (attendanceStatus == AttendanceStatus.PRESENT) {
//                TrackingSession trackingSession = new TrackingSession();
//                trackingSession.setEmployee(employee);
//                trackingSession.setEmployeeAttendance(saved);
//                trackingSession.setDate(LocalDate.now());
//                trackingSession.setStartTime(LocalDateTime.now());
//                trackingSession.setStatus(TrackingSessionStatus.ACTIVE);
//                trackingSession.setTotalDistanceKm(0.0);
//                trackingSession.setPointCount(0);
//                trackingSessionRepository.save(trackingSession);
//
//                log.info("Employee {} marked PRESENT. TrackingSession created.", employee.getEmployeeId());
//
//                return new AttendanceMarkResponse(
//                        saved.getEmployeeAttendanceId(),
//                        trackingSession.getId(),
//                        attendanceStatus.name(),
//                        "Attendance marked. Tracking started."
//                );
//            }
//
//            log.info("Employee {} marked ABSENT.", employee.getEmployeeId());
//
//            return new AttendanceMarkResponse(
//                    saved.getEmployeeAttendanceId(),
//                    null,
//                    attendanceStatus.name(),
//                    "Attendance marked as Absent."
//            );
//
//        } catch (DataIntegrityViolationException e) {
//            throw new DuplicateRecordException(
//                    "You have already marked your attendance for today.");
//        }
//    }
//}