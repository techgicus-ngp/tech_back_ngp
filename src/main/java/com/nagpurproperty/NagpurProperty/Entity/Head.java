package com.nagpurproperty.NagpurProperty.Entity;


import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeStatus;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeZone;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.Gender;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Set;

@Entity
public class Head {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long headId;

    private String name;

    private String emailId;

    private String password;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private String phoneNumber;

    private String resetToken;
    private LocalDateTime tokenExpiry;

    @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinTable(name = "USER_ROLE", joinColumns = {
            @JoinColumn(name = "USER_ID", referencedColumnName = "emailId")
    },
            inverseJoinColumns = {
                    @JoinColumn(name = "ROLE_ID")
            }

    )
    private Set<Role> Role;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;


    @Enumerated(EnumType.STRING)
    private EmployeeStatus employeeStatus;

    @Enumerated(EnumType.STRING)
    private EmployeeZone employeeZone;

    public Head() {
    }


    public Head(Long headId, String name, String emailId, String password, Gender gender, String phoneNumber, String resetToken, LocalDateTime tokenExpiry, Set<com.nagpurproperty.NagpurProperty.Entity.Role> role, Department department, EmployeeStatus employeeStatus, EmployeeZone employeeZone) {
        this.headId = headId;
        this.name = name;
        this.emailId = emailId;
        this.password = password;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
        this.resetToken = resetToken;
        this.tokenExpiry = tokenExpiry;
        Role = role;
        this.department = department;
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

    public String getResetToken() {
        return resetToken;
    }

    public void setResetToken(String resetToken) {
        this.resetToken = resetToken;
    }

    public LocalDateTime getTokenExpiry() {
        return tokenExpiry;
    }

    public void setTokenExpiry(LocalDateTime tokenExpiry) {
        this.tokenExpiry = tokenExpiry;
    }

    public Set<com.nagpurproperty.NagpurProperty.Entity.Role> getRole() {
        return Role;
    }

    public void setRole(Set<com.nagpurproperty.NagpurProperty.Entity.Role> role) {
        Role = role;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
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