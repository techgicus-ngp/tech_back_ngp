package com.nagpurproperty.NagpurProperty.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;


@Entity
@Table(name = "location_points", indexes = {
        @Index(name = "idx_loc_session", columnList = "session_id, captured_at"),
        @Index(name = "idx_loc_employee", columnList = "employee_id, captured_at")
})
@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@Builder
public class LocationPoint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "session_id", nullable = false)
    private TrackingSession session;

    // Link to your EmployeeRegister (not User)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    private EmployeeRegister employee;

    @Column(nullable = false)
    private Double lat;

    @Column(nullable = false)
    private Double lng;

    private String address;
    private Double accuracy;
    private Double speed;
    private Integer batteryLevel;

    @Column(nullable = false)
    private LocalDateTime capturedAt;   // when device recorded it

    private LocalDateTime receivedAt;   // when server received it

    @PrePersist
    void prePersist() {
        if (receivedAt == null) receivedAt = LocalDateTime.now();
    }
}
