package com.nagpurproperty.NagpurProperty.DTO.EngineerDto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class EngineerDto {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email")
    private String email;

    @NotBlank(message = "Password is required")
    private String password;

    @Pattern(
            regexp = "^[0-9]{10}$",
            message = "Phone number must be 10 digits"
    )
    private String phoneNumber;
    private String address;
    private String designation;        // optional, plain string

    @NotNull(message = "Date of joining is required")
    @PastOrPresent(message = "Date of joining cannot be in future")
    private LocalDate dateOfJoining;
    // ADDED — needed when updating status to RESIGNED/TERMINATED
    // Optional on register (will be null)
    private LocalDate lastWorkingDate;

    @Past(message = "Date of birth must be in the past")
    private LocalDate dateOfBirth;

    @NotNull(message = "Salary per month is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Salary must be greater than 0")
    private BigDecimal salaryPerMonth;

    @Pattern(
            regexp = "^[0-9]{10}$",
            message = "Emergency contact must be 10 digits"
    )
    private String emergencyContact;

    @Pattern(
            regexp = "^[0-9]{12}$",
            message = "Aadhar number must be 12 digits"
    )
    private String aadharNumber;

    @Pattern(
            regexp = "^[A-Z]{5}[0-9]{4}[A-Z]{1}$",
            message = "Invalid PAN number format"
    )
    private String panNumber;
    private String bloodGroup;


    @NotNull(message = "monthly welfare amount is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "monthly welfare amount must be greater than 0")
    private BigDecimal monthlyWelfareDeduction = BigDecimal.ZERO;


    @NotNull(message = "welfare balance amount is required")
    private BigDecimal welfareBalance = BigDecimal.ZERO;

}
