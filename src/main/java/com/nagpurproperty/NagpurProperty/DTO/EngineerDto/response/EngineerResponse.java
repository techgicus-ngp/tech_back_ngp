package com.nagpurproperty.NagpurProperty.DTO.EngineerDto.response;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class EngineerResponse {
    private Long id;
    private String name;
    private String email;
    private String phoneNumber;
    private String address;
    private String designation;        // optional, plain string
    private LocalDate dateOfJoining;
    private LocalDate lastWorkingDate;   // ADDED
    private LocalDate dateOfBirth;
    private BigDecimal salaryPerMonth;
    private BigDecimal salaryPerDay;
    private String emergencyContact;
    private String aadharNumber;
    private String panNumber;
    private String bloodGroup;
    private EmployeeStatus engineerStatus;
    private String aadharCardStr;
    private String resumeStr;
    private BigDecimal welfareAmount;

}
