package com.nagpurproperty.NagpurProperty.Service;


import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.request.MarkedAttendanceEmpDetails;
import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.request.MarkedEmpAttendanceRequest;

import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.EmployeeAttendanceResponse;
import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.MonthlyAttendanceReportDto;
import com.nagpurproperty.NagpurProperty.Entity.*;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.AttendanceStatus;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeStatus;
import com.nagpurproperty.NagpurProperty.Exception.HolidayException;
import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
import com.nagpurproperty.NagpurProperty.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class EmployeeAttendanceService {

       private AttendanceSessionRepository attendanceSessionRepository;

       private EmployeeAttendanceRepository employeeAttendanceRepository;

       private EmployeeRepository employeeRepository;

       private HolidayRepository holidayRepository;

       private DepartmentRepository departmentRepository;

       private AttendanceReportRepository attendanceReportRepository;

    @Autowired
    public EmployeeAttendanceService(AttendanceSessionRepository attendanceSessionRepository, EmployeeAttendanceRepository employeeAttendanceRepository, EmployeeRepository employeeRepository,
                                     HolidayRepository holidayRepository, DepartmentRepository departmentRepository,AttendanceReportRepository attendanceReportRepository) {
        this.attendanceSessionRepository = attendanceSessionRepository;
        this.employeeAttendanceRepository = employeeAttendanceRepository;
        this.employeeRepository = employeeRepository;
        this.holidayRepository = holidayRepository;
        this.departmentRepository = departmentRepository;
        this.attendanceReportRepository = attendanceReportRepository;
    }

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

        List<EmployeeAttendanceResponse> employeeAttendanceResponses = employeeAttendanceRepository
                .findAllByAttendanceSession_AttendanceSessionId(attendanceSession.get().getAttendanceSessionId());

        return employeeAttendanceResponses;
    }



      public List<EmployeeAttendanceResponse> markedAttendance(MarkedEmpAttendanceRequest markedEmpAttendanceRequest){

          Optional<AttendanceSession> attendanceSession = attendanceSessionRepository
                  .findByAttendanceDateAndDepartment_DepartmentId(markedEmpAttendanceRequest.getAttendanceDate(),
                          markedEmpAttendanceRequest.getDepartmentId());


          if (attendanceSession.isEmpty()){

              Department department = departmentRepository.findById(markedEmpAttendanceRequest.getDepartmentId())
                      .orElseThrow(()-> new ResourceNotFoundException("Department with id : "+markedEmpAttendanceRequest.getDepartmentId()+" is not found"));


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
                      .collect(Collectors.toMap(MarkedAttendanceEmpDetails::getEmployeeId,MarkedAttendanceEmpDetails::getAttendanceStatus));

              List<EmployeeAttendance> attendances = new ArrayList<>();


              for (EmployeeRegister employee : eligibleEmployees){

                  AttendanceStatus status = markedEmployeeStatus.getOrDefault(employee.getEmployeeId(),AttendanceStatus.ABSENT);

                  EmployeeAttendance employeeAttendance = new EmployeeAttendance();
                  employeeAttendance.setEmployee(employee);
                  employeeAttendance.setAttendanceStatus(status);
                  employeeAttendance.setAttendanceSession(saveAttendanceSession);

                  attendances.add(employeeAttendance);
              }

             List<EmployeeAttendance>  saveEmployeeAttendances = employeeAttendanceRepository.saveAll(attendances);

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

          List<EmployeeAttendance> employeeAttendances = employeeAttendanceRepository
                  .findAllByAttendanceSession(attendanceSession.get());

          Map<Long,AttendanceStatus> employeeAttendanceStatus = markedEmpAttendanceRequest.getAttendanceEmpDetails()
                  .stream()
                  .collect(Collectors.toMap(MarkedAttendanceEmpDetails::getEmployeeId,MarkedAttendanceEmpDetails::getAttendanceStatus));

          for (EmployeeAttendance employeeAttendance : employeeAttendances){
              AttendanceStatus status = employeeAttendanceStatus.get(employeeAttendance.getEmployee().getEmployeeId());

              employeeAttendance.setAttendanceStatus(status);
          }

         List<EmployeeAttendance> saveEmployeeAttendances =  employeeAttendanceRepository.saveAll(employeeAttendances);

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



      public List<MonthlyAttendanceReportDto> generateMontlyEmployeeAttendanceReport(LocalDate monthStartDate, Long departmentId){
           return attendanceReportRepository.getMonthlyAttendanceReport(monthStartDate,departmentId);
      }







}