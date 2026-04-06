package com.nagpurproperty.NagpurProperty.Entity;



import com.nagpurproperty.NagpurProperty.Entity.enumeration.AttendanceStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "engineer_attendance")
public class EngineerAttendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long engineerAttendanceId;

    @ManyToOne
    @JoinColumn(name = "engineer_id")
    private Engineer engineer;

    @Enumerated(EnumType.STRING)
    private AttendanceStatus attendanceStatus;

    @ManyToOne
    @JoinColumn(name = "engineer_attendance_session_id")
    private EngineerAttendanceSession engineerAttendanceSession;

}