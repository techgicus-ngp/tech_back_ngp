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
@Table(name = "engineer_attendance",
       uniqueConstraints = {
               @UniqueConstraint(
                       columnNames = {"engineer_id", "attendance_date"}
               )
       },
       indexes = {
        // For monthly attendance reports
        @Index(
                name = "idx_engineer_attendance_engineer_date",
                columnList = "engineer_id, attendance_date"
        ),
               // For date-based searches
               @Index(
                       name = "idx_engineer_attendance_date",
                       columnList = "attendance_date"
               )
       }
)
public class EngineerAttendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long engineerAttendanceId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "engineer_id")
    private Engineer engineer;

    @Column(name = "attendance_date", nullable = false)
    private LocalDate attendanceDate;

    // ── CHECK-IN ──────────────────────────────────────────
    @Column(name = "check_in_time")
    private LocalDateTime checkInTime;

    @Enumerated(EnumType.STRING)
    // PRESENT (09:00–09:15) or LATE (after 09:15)
    private EngineerAttendanceStatus attendanceStatus;

    // Live location at check-in
    @Column(name = "check_in_latitude")
    private Double checkInLatitude;

    @Column(name = "check_in_longitude")
    private Double checkInLongitude;

    @Column(name = "check_in_address", columnDefinition = "TEXT")
    private String checkInAddress;

    // FAMILIAR or SUSPICIOUS based on 10-day location history
    @Enumerated(EnumType.STRING)
    @Column(name = "location_status")
    private LocationStatus locationStatus;

    // ── BIKE READING ──────────────────────────────────────
    @Column(name = "manual_bike_reading_in")
    private Double manualBikeReadingIn;        // number engineer typed manually

//    @Column(name = "ocr_bike_reading_in")
//    private Double ocrBikeReadingIn;           // extracted from photo via OCR

//    @Column(name = "bike_reading_match_in")
//    private Boolean bikeReadingMatchIn;        // true = OCR matches manual within tolerance

    @Column(name = "bike_reading_photo_path_in")
    private String bikeReadingPhotoPathIn;     // saved path of uploaded photo

    // ── CHECK-OUT ─────────────────────────────────────────
    @Column(name = "check_out_time")
    private LocalDateTime checkOutTime;

    @Column(name = "check_out_latitude")
    private Double checkOutLatitude;

    @Column(name = "check_out_longitude")
    private Double checkOutLongitude;

    @Column(name = "check_out_address", columnDefinition = "TEXT")
    private String checkOutAddress;

    // ── BIKE READING ──────────────────────────────────────
    @Column(name = "manual_bike_reading_out")
    private Double manualBikeReadingOut;        // number engineer typed manually

//    @Column(name = "ocr_bike_reading_out")
//    private Double ocrBikeReadingOut;
//
//    @Column(name = "bike_reading_match_out")
//    private Boolean bikeReadingMatchOut;

    @Column(name = "bike_reading_photo_path_out")
    private String bikeReadingPhotoPathOut;

    private Long workedMinutes; // e.g. 7.5

    // ── AUDIT ─────────────────────────────────────────────
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    private Boolean autoCheckOut;

    private String note;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        autoCheckOut = false;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public enum LocationStatus {
        FAMILIAR,    // matches 10-day location history within 500m
        SUSPICIOUS   // doesn't match any known location
    }

    public enum EngineerAttendanceStatus {
        PRESENT,
        ABSENT,
        HALF_DAY,
        LATE
    }

}