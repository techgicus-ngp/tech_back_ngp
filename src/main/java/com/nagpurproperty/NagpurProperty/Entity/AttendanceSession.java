package com.nagpurproperty.NagpurProperty.Entity;

import jakarta.persistence.*;


import java.time.LocalDate;
import java.time.LocalDateTime;


// this session is only for the employee attendance
@Entity
//This is single index but i usually query both attandance date and department so,composite idex is ideal.
//single indexing only if you filter independently on the column often.
//@Table(indexes ={
//        @Index(name = "idx_attendance_date",columnList = "attendanceDate"),
//        @Index(name = "idx_department_id",columnList = "department_id")
//})

//composite index
@Table(indexes = {
        @Index(name = "idx_attendance_date_department",columnList = "attendanceDate, department_id")
},
uniqueConstraints = @UniqueConstraint(
        name = "uq_date_department",
        columnNames = {"attendanceDate","department_id"}))
public class AttendanceSession {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long attendanceSessionId;

    private LocalDate attendanceDate;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public AttendanceSession() {}

    public AttendanceSession(Long attendanceSessionId, LocalDate attendanceDate, Department department, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.attendanceSessionId = attendanceSessionId;
        this.attendanceDate = attendanceDate;
        this.department = department;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getAttendanceSessionId() {
        return attendanceSessionId;
    }

    public void setAttendanceSessionId(Long attendanceSessionId) {
        this.attendanceSessionId = attendanceSessionId;
    }

    public LocalDate getAttendanceDate() {
        return attendanceDate;
    }

    public void setAttendanceDate(LocalDate attendanceDate) {
        this.attendanceDate = attendanceDate;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}