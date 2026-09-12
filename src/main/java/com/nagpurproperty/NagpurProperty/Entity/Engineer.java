package com.nagpurproperty.NagpurProperty.Entity;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;


@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Engineer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @Column(unique = true)
    private String email;
    private String password;
    private String phoneNumber;
    private String address;
    private String designation;        // optional, plain string
    private LocalDate dateOfBirth;

    private String resetToken;
    private LocalDateTime tokenExpiry;

    private LocalDate dateOfJoining;

    private LocalDate lastWorkingDate;

    private BigDecimal salaryPerMonth;

    private BigDecimal salaryPerDay;

    private String emergencyContact;

    private String aadharNumber;

    private String panNumber;

    private String bloodGroup;

    @Enumerated(EnumType.STRING)
    private EmployeeStatus engineerStatus;

    private String aadharCardStr;

    private String resumeStr;

    @ManyToMany(mappedBy = "engineers")
    @JsonManagedReference(value = "engineers-project")
    private Set<Project> allowedSite = new HashSet<>();

    @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinTable(name = "USER_ROLE", joinColumns = {
            @JoinColumn(name = "USER_ID", referencedColumnName = "email",unique = true)
    },
            inverseJoinColumns = {
                    @JoinColumn(name = "ROLE_ID")
            }

    )
    private Set<Role> role;


    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @Column(nullable = false)
    private BigDecimal monthlyWelfareDeduction = BigDecimal.ZERO;

    @Column(nullable = false)
    private BigDecimal welfareBalance = BigDecimal.ZERO;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

}
