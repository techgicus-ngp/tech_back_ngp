package com.nagpurproperty.NagpurProperty.Entity;


import com.nagpurproperty.NagpurProperty.Entity.enumeration.AttendanceStatus;
import jakarta.persistence.*;


import java.time.LocalDateTime;


@Entity
@Table(
        uniqueConstraints = @UniqueConstraint(
                name = "uq_employee_session",
                columnNames = {"employee_id", "attendance_session_id"}  // one record per employee per session
        )
)
public class EmployeeAttendance {

     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long employeeAttendanceId;

     @ManyToOne
     @JoinColumn(name = "employee_id")
     private EmployeeRegister employee;

     @Enumerated(EnumType.STRING)
     private AttendanceStatus attendanceStatus;


     @ManyToOne
     @JoinColumn(name = "attendance_session_id")
     private AttendanceSession attendanceSession;

     public EmployeeAttendance(){}
     public EmployeeAttendance(Long employeeAttendanceId, EmployeeRegister employee, AttendanceStatus attendanceStatus, AttendanceSession attendanceSession) {
          this.employeeAttendanceId = employeeAttendanceId;
          this.employee = employee;
          this.attendanceStatus = attendanceStatus;
          this.attendanceSession = attendanceSession;
     }

     public Long getEmployeeAttendanceId() {
          return employeeAttendanceId;
     }

     public void setEmployeeAttendanceId(Long employeeAttendanceId) {
          this.employeeAttendanceId = employeeAttendanceId;
     }

     public EmployeeRegister getEmployee() {
          return employee;
     }

     public void setEmployee(EmployeeRegister employee) {
          this.employee = employee;
     }

     public AttendanceStatus getAttendanceStatus() {
          return attendanceStatus;
     }

     public void setAttendanceStatus(AttendanceStatus attendanceStatus) {
          this.attendanceStatus = attendanceStatus;
     }

     public AttendanceSession getAttendanceSession() {
          return attendanceSession;
     }

     public void setAttendanceSession(AttendanceSession attendanceSession) {
          this.attendanceSession = attendanceSession;
     }
}