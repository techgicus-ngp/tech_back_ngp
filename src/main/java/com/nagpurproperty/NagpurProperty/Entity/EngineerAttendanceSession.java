package com.nagpurproperty.NagpurProperty.Entity;



import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;



@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(
        name = "engineer_attendance_session",
        indexes = {
                @Index(name = "idx_engineer_attendance_date", columnList = "attendanceDate")
        },
        uniqueConstraints = @UniqueConstraint(columnNames = "attendanceDate")
)
public class EngineerAttendanceSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long engineerAttendanceSessionId;

    private LocalDate attendanceDate;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}
