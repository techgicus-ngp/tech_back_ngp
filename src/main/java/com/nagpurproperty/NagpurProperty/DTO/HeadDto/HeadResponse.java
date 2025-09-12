package com.nagpurproperty.NagpurProperty.DTO.HeadDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeStatus;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeZone;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.Gender;

public class HeadResponse {

    private Long headId;

    private String name;

    private String emailId;

    private String password;

    private Gender gender;

    private String phoneNumber;

    private EmployeeStatus employeeStatus;

    private EmployeeZone employeeZone;

    public HeadResponse() {
    }

    public HeadResponse(Long headId, String name, String emailId, String password, Gender gender, String phoneNumber, EmployeeStatus employeeStatus, EmployeeZone employeeZone) {
        this.headId = headId;
        this.name = name;
        this.emailId = emailId;
        this.password = password;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
        this.employeeStatus = employeeStatus;
        this.employeeZone = employeeZone;
    }

    public Long getHeadId() {
        return headId;
    }

    public void setHeadId(Long headId) {
        this.headId = headId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public EmployeeStatus getEmployeeStatus() {
        return employeeStatus;
    }

    public void setEmployeeStatus(EmployeeStatus employeeStatus) {
        this.employeeStatus = employeeStatus;
    }

    public EmployeeZone getEmployeeZone() {
        return employeeZone;
    }

    public void setEmployeeZone(EmployeeZone employeeZone) {
        this.employeeZone = employeeZone;
    }
}