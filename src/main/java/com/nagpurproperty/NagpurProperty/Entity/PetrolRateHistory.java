package com.nagpurproperty.NagpurProperty.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "petrol_rate_history")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PetrolRateHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "rate_per_km", nullable = false)
    private BigDecimal ratePerKm;               // ₹5, ₹7, ₹8 etc

    @Column(name = "effective_from", nullable = false)
    private LocalDate effectiveFrom;            // rate valid FROM this date

    @Column(name = "effective_to")
    private LocalDate effectiveTo;              // null = currently active rate

    @Column(name = "changed_by")
    private String changedBy;                   // admin who changed it

    @Column(name = "remark", columnDefinition = "TEXT")
    private String remark;                      // why was rate changed

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
