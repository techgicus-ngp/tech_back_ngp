package com.nagpurproperty.NagpurProperty.Entity;


import com.nagpurproperty.NagpurProperty.Entity.enumeration.TrackingSessionStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tracking_sessions")
@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@Builder
public class TrackingSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Link to your EmployeeRegister (not User)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    private EmployeeRegister employee;

    // Link to your EmployeeAttendance
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_attendance_id", nullable = false)
    private EmployeeAttendance employeeAttendance;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private LocalDateTime startTime;

    private LocalDateTime endTime;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 20)
    private TrackingSessionStatus status;

    @Column(name = "total_distance_km")
    private Double totalDistanceKm = 0.0;

    @Column(name = "point_count")
    private Integer pointCount = 0;

    @Column(name = "encoded_polyline", columnDefinition = "TEXT")
    private String encodedPolyline;


}
