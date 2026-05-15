package com.nagpurproperty.NagpurProperty.Service;


import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.request.MarkedAttendanceEmpDetails;
import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.request.MarkedEmpAttendanceRequest;

import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.AttendanceMarkResponse;
import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.EmployeeAttendanceResponse;
import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.MonthlyAttendanceReportDto;
import com.nagpurproperty.NagpurProperty.Entity.*;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.AttendanceStatus;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeStatus;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TrackingSessionStatus;
import com.nagpurproperty.NagpurProperty.Exception.AttendanceAlreadyMarkedException;
import com.nagpurproperty.NagpurProperty.Exception.DuplicateRecordException;
import com.nagpurproperty.NagpurProperty.Exception.HolidayException;
import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
import com.nagpurproperty.NagpurProperty.Repository.*;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmployeeAttendanceService {

       private final AttendanceSessionRepository attendanceSessionRepository;

       private final EmployeeAttendanceRepository employeeAttendanceRepository;

       private final EmployeeRepository employeeRepository;

       private final HolidayRepository holidayRepository;

       private final DepartmentRepository departmentRepository;

       private final AttendanceReportRepository attendanceReportRepository;

       private final TrackingSessionRepository trackingSessionRepository;

       private final EmployeeAttendanceSessionService attendanceSessionService;

      private final EmployeeAttendanceMarkingService employeeAttendanceMarkingService;

    public List<EmployeeAttendanceResponse> getEmployeeAttendance(Long departmentId, LocalDate attendanceDate){

        Boolean isHoliday = holidayRepository.existsByDate(attendanceDate);

        if (isHoliday){
            throw new HolidayException("Attendance cannot be marked. " + attendanceDate + " is a holiday.");
        }

        Optional<AttendanceSession> attendanceSession = attendanceSessionRepository
                .findByAttendanceDateAndDepartment_DepartmentId(attendanceDate,departmentId);

        if (attendanceSession.isEmpty()){
            List<EmployeeRegister> employees = employeeRepository
                    .findAllByDepartment_DepartmentIdAndEmployeeStatusAndDateOfJoiningLessThanEqual(
                            departmentId, EmployeeStatus.WORKING,
                            attendanceDate);

            List<EmployeeAttendanceResponse> employeeAttendanceResponses = employees.stream()
                    .map(employee -> {
                        EmployeeAttendanceResponse employeeAttendanceResponse = new EmployeeAttendanceResponse();
                        employeeAttendanceResponse.setEmployeeId(employee.getEmployeeId());
                        employeeAttendanceResponse.setEmployeeCode(employee.getEmployeeCode());
                        employeeAttendanceResponse.setEmployeeName(employee.getEmployeeName());
                        employeeAttendanceResponse.setDesignation(employee.getDesignation());
                        employeeAttendanceResponse.setPhoneNumber(employee.getPhoneNumber());
                        return employeeAttendanceResponse;
                    }).toList();

            return employeeAttendanceResponses;
        }

        // ── Session exists — sync any newly registered employee ──────
        syncNewlyRegisteredEmployeeIntoSession(attendanceSession.get(),attendanceDate);


        List<EmployeeAttendanceResponse> employeeAttendanceResponses = employeeAttendanceRepository
                .findAllByAttendanceSession_AttendanceSessionId(attendanceSession.get().getAttendanceSessionId());

        return employeeAttendanceResponses;
    }



      public List<EmployeeAttendanceResponse> markedAttendance(MarkedEmpAttendanceRequest markedEmpAttendanceRequest){

        try {
            Optional<AttendanceSession> attendanceSession = attendanceSessionRepository
                    .findByAttendanceDateAndDepartment_DepartmentId(markedEmpAttendanceRequest.getAttendanceDate(),
                            markedEmpAttendanceRequest.getDepartmentId());


            if (attendanceSession.isEmpty()) {

                Department department = departmentRepository.findById(markedEmpAttendanceRequest.getDepartmentId())
                        .orElseThrow(() -> new ResourceNotFoundException("Department with id : " + markedEmpAttendanceRequest.getDepartmentId() + " is not found"));


                AttendanceSession newAttendanceSession = new AttendanceSession();
                newAttendanceSession.setDepartment(department);
                newAttendanceSession.setAttendanceDate(markedEmpAttendanceRequest.getAttendanceDate());
                newAttendanceSession.setCreatedAt(LocalDateTime.now());
                newAttendanceSession.setUpdatedAt(LocalDateTime.now());

                AttendanceSession saveAttendanceSession = attendanceSessionRepository.save(newAttendanceSession);

                //fetch all eligible employee which attendance we can be marked
                List<EmployeeRegister> eligibleEmployees = employeeRepository.findAllByDepartment_DepartmentIdAndEmployeeStatusAndDateOfJoiningLessThanEqual(
                        department.getDepartmentId(),
                        EmployeeStatus.WORKING,
                        markedEmpAttendanceRequest.getAttendanceDate()
                );


//              // convert marked employee ids into Set
//              Set<Long> markedEmployeeIds = markedEmpAttendanceRequest.getAttendanceEmpDetails()
//                      .stream()
//                      .map(MarkedAttendanceEmpDetails::getEmployeeId)
//                      .collect(Collectors.toSet());


                // Map employee id with stust
                Map<Long, AttendanceStatus> markedEmployeeStatus = markedEmpAttendanceRequest.getAttendanceEmpDetails()
                        .stream()
                        .collect(Collectors.toMap(MarkedAttendanceEmpDetails::getEmployeeId, MarkedAttendanceEmpDetails::getAttendanceStatus));

                List<EmployeeAttendance> attendances = new ArrayList<>();


                for (EmployeeRegister employee : eligibleEmployees) {

                    AttendanceStatus status = markedEmployeeStatus.getOrDefault(employee.getEmployeeId(), AttendanceStatus.ABSENT);

                    EmployeeAttendance employeeAttendance = new EmployeeAttendance();
                    employeeAttendance.setEmployee(employee);
                    employeeAttendance.setAttendanceStatus(status);
                    employeeAttendance.setAttendanceSession(saveAttendanceSession);

                    attendances.add(employeeAttendance);
                }

                List<EmployeeAttendance> saveEmployeeAttendances = employeeAttendanceRepository.saveAll(attendances);

                List<EmployeeAttendanceResponse> employeeAttendanceResponses = saveEmployeeAttendances.stream()
                        .map(employeeAttendance -> {
                            EmployeeRegister employee = employeeAttendance.getEmployee();
                            EmployeeAttendanceResponse employeeAttendanceResponse = new EmployeeAttendanceResponse();
                            employeeAttendanceResponse.setEmployeeName(employee.getEmployeeName());
                            employeeAttendanceResponse.setEmployeeCode(employee.getEmployeeCode());
                            employeeAttendanceResponse.setEmployeeId(employee.getEmployeeId());
                            employeeAttendanceResponse.setDesignation(employee.getDesignation());
                            employeeAttendanceResponse.setPhoneNumber(employee.getPhoneNumber());
                            employeeAttendanceResponse.setAttendanceStatus(employeeAttendance.getAttendanceStatus());

                            return employeeAttendanceResponse;
                        }).toList();

                return employeeAttendanceResponses;


            }

            // ── EXISTING SESSION ──────────────────────────────────────────
            // Sync newly registered employee first before applying updates
            syncNewlyRegisteredEmployeeIntoSession(
                    attendanceSession.get(), markedEmpAttendanceRequest.getAttendanceDate());

            List<EmployeeAttendance> employeeAttendances = employeeAttendanceRepository
                    .findAllByAttendanceSession(attendanceSession.get());

            Map<Long, AttendanceStatus> employeeAttendanceStatus = markedEmpAttendanceRequest.getAttendanceEmpDetails()
                    .stream()
                    .collect(Collectors.toMap(MarkedAttendanceEmpDetails::getEmployeeId, MarkedAttendanceEmpDetails::getAttendanceStatus));

            for (EmployeeAttendance employeeAttendance : employeeAttendances) {
                AttendanceStatus status = employeeAttendanceStatus.get(employeeAttendance.getEmployee().getEmployeeId());

                employeeAttendance.setAttendanceStatus(status);
            }

            List<EmployeeAttendance> saveEmployeeAttendances = employeeAttendanceRepository.saveAll(employeeAttendances);

            List<EmployeeAttendanceResponse> employeeAttendanceResponses = saveEmployeeAttendances.stream()
                    .map(employeeAttendance -> {
                        EmployeeRegister employee = employeeAttendance.getEmployee();
                        EmployeeAttendanceResponse employeeAttendanceResponse = new EmployeeAttendanceResponse();
                        employeeAttendanceResponse.setEmployeeName(employee.getEmployeeName());
                        employeeAttendanceResponse.setEmployeeCode(employee.getEmployeeCode());
                        employeeAttendanceResponse.setEmployeeId(employee.getEmployeeId());
                        employeeAttendanceResponse.setDesignation(employee.getDesignation());
                        employeeAttendanceResponse.setPhoneNumber(employee.getPhoneNumber());
                        employeeAttendanceResponse.setAttendanceStatus(employeeAttendance.getAttendanceStatus());

                        return employeeAttendanceResponse;
                    }).toList();

            return employeeAttendanceResponses;
        } catch (DataIntegrityViolationException exception) {
            throw new AttendanceAlreadyMarkedException(
                    "Attendance for " + markedEmpAttendanceRequest.getAttendanceDate() +
                            " is already being marked by someone else. Please refresh and try again."
            );
        }
      }



      public List<MonthlyAttendanceReportDto> generateMontlyEmployeeAttendanceReport(LocalDate monthStartDate, Long departmentId){
           return attendanceReportRepository.getMonthlyAttendanceReport(monthStartDate,departmentId);
      }


     public AttendanceMarkResponse selfMarkAttendance(Long employeeId,AttendanceStatus attendanceStatus){

        EmployeeRegister employee = employeeRepository.findById(employeeId)
                .orElseThrow(()-> new ResourceNotFoundException("Employee not found with id : "+employeeId));

         // 2. Find today's session OR auto-create it
        AttendanceSession session =  attendanceSessionService.findOrCreateSession(LocalDate.now(),employee.getDepartment());

         // Step 3 — AFTER session committed → run main logic in its own transaction
         return employeeAttendanceMarkingService.markAttendance(employee, session, attendanceStatus);

    }




    // ─────────────────────────────────────────────────────────────────
    // KEY FIX: sync newly registered engineers into existing session
    //
    // Scenario: Attendance already marked for 2026-01-15 with 3 engineers.
    // Then a new engineer is registered with joinDate 2026-01-10.
    // Next time attendance is fetched/marked for 2026-01-15, this method
    // detects the new engineer is missing from the session and adds them
    // with ABSENT status (safe default — admin can update if needed).
    // ─────────────────────────────────────────────────────────────────
    private void syncNewlyRegisteredEmployeeIntoSession(AttendanceSession session,
                                                         LocalDate attendanceDate) {
        // All engineers currently recorded in this session
        List<EmployeeAttendance> currentAttendances =
                employeeAttendanceRepository.findAllByAttendanceSession(session);

        // Set of engineer IDs already in this session
        Set<Long> alreadyPresentIds = currentAttendances.stream()
                .map(ea -> ea.getEmployee().getEmployeeId())
                .collect(Collectors.toSet());

        // All eligible engineers for this date
        List<EmployeeRegister> allEligible = employeeRepository
                .findAllByDepartment_DepartmentIdAndEmployeeStatusAndDateOfJoiningLessThanEqual(currentAttendances.get(0).getEmployee().getDepartment().getDepartmentId(),
                        EmployeeStatus.WORKING,attendanceDate);

        // Find engineers who are eligible but NOT yet in the session
        List<EmployeeRegister> newEmployees = allEligible.stream()
                .filter(emp -> !alreadyPresentIds.contains(emp.getEmployeeId()))
                .collect(Collectors.toList());

        // Nothing new to sync
        if (newEmployees.isEmpty()) {
            return;
        }

        // Add new engineers with ABSENT as safe default
        List<EmployeeAttendance> newAttendances = newEmployees.stream()
                .map(emp -> {
                    EmployeeAttendance ea = new EmployeeAttendance();
                    ea.setEmployee(emp);
                    ea.setAttendanceSession(session);
                    ea.setAttendanceStatus(null);
                    return ea;
                }).collect(Collectors.toList());

        employeeAttendanceRepository.saveAll(newAttendances);
    }



}