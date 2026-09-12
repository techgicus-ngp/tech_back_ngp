package com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response;


import com.nagpurproperty.NagpurProperty.Entity.enumeration.AssigneeType;

public class EmployeeAndHeadResponse {
    private Long id;
    private AssigneeType employeeType;
    private String employeeName;
    private String phoneNumber;
    private String email;

    public EmployeeAndHeadResponse() {
    }

    public EmployeeAndHeadResponse(Long id, AssigneeType employeeType, String employeeName, String phoneNumber,String email) {
        this.id = id;
        this.employeeType = employeeType;
        this.employeeName = employeeName;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public AssigneeType getEmployeeType() {
        return employeeType;
    }

    public void setEmployeeType(AssigneeType employeeType) {
        this.employeeType = employeeType;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}