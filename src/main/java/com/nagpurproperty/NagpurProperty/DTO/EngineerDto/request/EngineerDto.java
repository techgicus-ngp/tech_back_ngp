package com.nagpurproperty.NagpurProperty.DTO.EngineerDto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class EngineerDto {
    private String name;
    private String email;
    private String password;
    private String phoneNumber;
    private String address;
    private String designation;        // optional, plain string
    private LocalDate dateOfJoining;
    // ADDED — needed when updating status to RESIGNED/TERMINATED
    // Optional on register (will be null)
    private LocalDate lastWorkingDate;
    private LocalDate dateOfBirth;
    private BigDecimal salaryPerMonth;
    private String emergencyContact;
    private String aadharNumber;
    private String panNumber;
    private String bloodGroup;

}
