package com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeStatus;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeZone;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.Gender;

import java.math.BigDecimal;
import java.time.LocalDate;



public class EmployeeRegisterResponse {
    private Long employeeId;
    private String employeeCode;
    private String employeeName;
    private String emailId;
    private String phoneNumber;
    private String address;
    private Gender gender;
    private String designation;
    private LocalDate dateOfJoining;
    private LocalDate dateOfBirth;
    private BigDecimal salaryPerMonth;
    private String emergencyContact;
    private EmployeeStatus employeeStatus;
    private String aadharNumber;
    private String panNumber;
    private String bloodGroup;
    private EmployeeZone employeeZone;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private LocalDate lastWorkingDate;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String departmentName;
    public EmployeeRegisterResponse(){}


    public EmployeeRegisterResponse(Long employeeId, String employeeCode, String employeeName, String emailId, String phoneNumber, String address, Gender gender, String designation, LocalDate dateOfJoining, LocalDate dateOfBirth, BigDecimal salaryPerMonth, String emergencyContact, EmployeeStatus employeeStatus, String aadharNumber, String panNumber, String bloodGroup, EmployeeZone employeeZone, LocalDate lastWorkingDate, String departmentName) {
        this.employeeId = employeeId;
        this.employeeCode = employeeCode;
        this.employeeName = employeeName;
        this.emailId = emailId;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.gender = gender;
        this.designation = designation;
        this.dateOfJoining = dateOfJoining;
        this.dateOfBirth = dateOfBirth;
        this.salaryPerMonth = salaryPerMonth;
        this.emergencyContact = emergencyContact;
        this.employeeStatus = employeeStatus;
        this.aadharNumber = aadharNumber;
        this.panNumber = panNumber;
        this.bloodGroup = bloodGroup;
        this.employeeZone = employeeZone;
        this.lastWorkingDate = lastWorkingDate;
        this.departmentName = departmentName;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeCode() {
        return employeeCode;
    }

    public void setEmployeeCode(String employeeCode) {
        this.employeeCode = employeeCode;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public LocalDate getDateOfJoining() {
        return dateOfJoining;
    }

    public void setDateOfJoining(LocalDate dateOfJoining) {
        this.dateOfJoining = dateOfJoining;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public BigDecimal getSalaryPerMonth() {
        return salaryPerMonth;
    }

    public void setSalaryPerMonth(BigDecimal salaryPerMonth) {
        this.salaryPerMonth = salaryPerMonth;
    }

    public String getEmergencyContact() {
        return emergencyContact;
    }

    public void setEmergencyContact(String emergencyContact) {
        this.emergencyContact = emergencyContact;
    }

    public EmployeeStatus getEmployeeStatus() {
        return employeeStatus;
    }

    public void setEmployeeStatus(EmployeeStatus employeeStatus) {
        this.employeeStatus = employeeStatus;
    }

    public String getAadharNumber() {
        return aadharNumber;
    }

    public void setAadharNumber(String aadharNumber) {
        this.aadharNumber = aadharNumber;
    }

    public String getPanNumber() {
        return panNumber;
    }

    public void setPanNumber(String panNumber) {
        this.panNumber = panNumber;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public LocalDate getLastWorkingDate() {
        return lastWorkingDate;
    }

    public void setLastWorkingDate(LocalDate lastWorkingDate) {
        this.lastWorkingDate = lastWorkingDate;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public EmployeeZone getEmployeeZone() {
        return employeeZone;
    }

    public void setEmployeeZone(EmployeeZone employeeZone) {
        this.employeeZone = employeeZone;
    }
}