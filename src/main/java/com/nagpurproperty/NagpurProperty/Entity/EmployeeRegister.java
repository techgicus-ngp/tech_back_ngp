//package com.nagpurproperty.NagpurProperty.Entity;
//
//import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeStatus;
//import com.nagpurproperty.NagpurProperty.Entity.enumeration.Gender;
//import jakarta.persistence.*;
//
//import java.math.BigDecimal;
//import java.time.LocalDate;
//
//
//@Entity
//public class EmployeeRegister {
//
//       @Id
//       @GeneratedValue(strategy = GenerationType.IDENTITY)
//       private Long employeeId;
//
//       private String employeeCode;
//
//       private String employeeName;
//
//       private String emailId;
//
//       private String phoneNumber;
//
//       private String address;
//
//       @Enumerated(EnumType.STRING)
//       private Gender gender;
//
//       private String designation;
//
//       private LocalDate dateOfJoining;
//
//       private LocalDate lastWorkingDate;
//
//       private LocalDate dateOfBirth;
//
//       private BigDecimal salaryPerMonth;
//
//       private BigDecimal salaryPerDay;
//
//       private String emergencyContact;
//
//       @Enumerated(EnumType.STRING)
//       private EmployeeStatus employeeStatus;
//
//       private String aadharNumber;
//
//       private String panNumber;
//
//       private String bloodGroup;
//
//    @ManyToOne
//    @JoinColumn(name = "department_id")
//    private Department department;
//       public EmployeeRegister(){}
//       public EmployeeRegister(Long employeeId, String employeeCode, String employeeName, String emailId, String phoneNumber, String address, Gender gender, String designation, LocalDate dateOfJoining, LocalDate lastWorkingDate, LocalDate dateOfBirth, BigDecimal salaryPerMonth, BigDecimal salaryPerDay, String emergencyContact, EmployeeStatus employeeStatus, String aadharNumber, String panNumber, String bloodGroup, Department department) {
//              this.employeeId = employeeId;
//              this.employeeCode = employeeCode;
//              this.employeeName = employeeName;
//              this.emailId = emailId;
//              this.phoneNumber = phoneNumber;
//              this.address = address;
//              this.gender = gender;
//              this.designation = designation;
//              this.dateOfJoining = dateOfJoining;
//              this.lastWorkingDate = lastWorkingDate;
//              this.dateOfBirth = dateOfBirth;
//              this.salaryPerMonth = salaryPerMonth;
//              this.salaryPerDay = salaryPerDay;
//              this.emergencyContact = emergencyContact;
//              this.employeeStatus = employeeStatus;
//              this.aadharNumber = aadharNumber;
//              this.panNumber = panNumber;
//              this.bloodGroup = bloodGroup;
//              this.department = department;
//       }
//
//       public Long getEmployeeId() {
//              return employeeId;
//       }
//
//       public void setEmployeeId(Long employeeId) {
//              this.employeeId = employeeId;
//       }
//
//       public String getEmployeeCode() {
//              return employeeCode;
//       }
//
//       public void setEmployeeCode(String employeeCode) {
//              this.employeeCode = employeeCode;
//       }
//
//       public String getEmployeeName() {
//              return employeeName;
//       }
//
//       public void setEmployeeName(String employeeName) {
//              this.employeeName = employeeName;
//       }
//
//       public String getEmailId() {
//              return emailId;
//       }
//
//       public void setEmailId(String emailId) {
//              this.emailId = emailId;
//       }
//
//       public String getPhoneNumber() {
//              return phoneNumber;
//       }
//
//       public void setPhoneNumber(String phoneNumber) {
//              this.phoneNumber = phoneNumber;
//       }
//
//       public String getAddress() {
//              return address;
//       }
//
//       public void setAddress(String address) {
//              this.address = address;
//       }
//
//       public Gender getGender() {
//              return gender;
//       }
//
//       public void setGender(Gender gender) {
//              this.gender = gender;
//       }
//
//       public String getDesignation() {
//              return designation;
//       }
//
//       public void setDesignation(String designation) {
//              this.designation = designation;
//       }
//
//       public LocalDate getDateOfJoining() {
//              return dateOfJoining;
//       }
//
//       public void setDateOfJoining(LocalDate dateOfJoining) {
//              this.dateOfJoining = dateOfJoining;
//       }
//
//       public LocalDate getLastWorkingDate() {
//              return lastWorkingDate;
//       }
//
//       public void setLastWorkingDate(LocalDate lastWorkingDate) {
//              this.lastWorkingDate = lastWorkingDate;
//       }
//
//       public LocalDate getDateOfBirth() {
//              return dateOfBirth;
//       }
//
//       public void setDateOfBirth(LocalDate dateOfBirth) {
//              this.dateOfBirth = dateOfBirth;
//       }
//
//       public BigDecimal getSalaryPerMonth() {
//              return salaryPerMonth;
//       }
//
//       public void setSalaryPerMonth(BigDecimal salaryPerMonth) {
//              this.salaryPerMonth = salaryPerMonth;
//       }
//
//       public BigDecimal getSalaryPerDay() {
//              return salaryPerDay;
//       }
//
//       public void setSalaryPerDay(BigDecimal salaryPerDay) {
//              this.salaryPerDay = salaryPerDay;
//       }
//
//       public String getEmergencyContact() {
//              return emergencyContact;
//       }
//
//       public void setEmergencyContact(String emergencyContact) {
//              this.emergencyContact = emergencyContact;
//       }
//
//       public EmployeeStatus getEmployeeStatus() {
//              return employeeStatus;
//       }
//
//       public void setEmployeeStatus(EmployeeStatus employeeStatus) {
//              this.employeeStatus = employeeStatus;
//       }
//
//       public String getAadharNumber() {
//              return aadharNumber;
//       }
//
//       public void setAadharNumber(String aadharNumber) {
//              this.aadharNumber = aadharNumber;
//       }
//
//       public String getPanNumber() {
//              return panNumber;
//       }
//
//       public void setPanNumber(String panNumber) {
//              this.panNumber = panNumber;
//       }
//
//       public String getBloodGroup() {
//              return bloodGroup;
//       }
//
//       public void setBloodGroup(String bloodGroup) {
//              this.bloodGroup = bloodGroup;
//       }
//
//       public Department getDepartment() {
//              return department;
//       }
//
//       public void setDepartment(Department department) {
//              this.department = department;
//       }
//}


package com.nagpurproperty.NagpurProperty.Entity;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeStatus;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeZone;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.Gender;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;


@Entity
public class EmployeeRegister {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long employeeId;

    private String employeeCode;

    private String employeeName;

    private String emailId;

    private String phoneNumber;

    private String address;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private String designation;

    private LocalDate dateOfJoining;

    private LocalDate lastWorkingDate;

    private LocalDate dateOfBirth;

    private BigDecimal salaryPerMonth;

    private BigDecimal salaryPerDay;

    private String emergencyContact;

    @Enumerated(EnumType.STRING)
    private EmployeeStatus employeeStatus;

    private String aadharNumber;

    private String panNumber;

    private String bloodGroup;

    private String password;

    @Enumerated(EnumType.STRING)
    private EmployeeZone employeeZone;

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

    @OneToMany(mappedBy = "employeeRegister", cascade = CascadeType.ALL)
    private List<EmployeeSiteVist> siteVisits;

    public EmployeeRegister(){}

    public EmployeeRegister(Long employeeId, String employeeCode, String employeeName, String emailId, String phoneNumber, String address, Gender gender, String designation, LocalDate dateOfJoining, LocalDate lastWorkingDate, LocalDate dateOfBirth, BigDecimal salaryPerMonth, BigDecimal salaryPerDay, String emergencyContact, EmployeeStatus employeeStatus, String aadharNumber, String panNumber, String bloodGroup, String password, EmployeeZone employeeZone, String resetToken, LocalDateTime tokenExpiry, Set<com.nagpurproperty.NagpurProperty.Entity.Role> role, Department department) {
        this.employeeId = employeeId;
        this.employeeCode = employeeCode;
        this.employeeName = employeeName;
        this.emailId = emailId;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.gender = gender;
        this.designation = designation;
        this.dateOfJoining = dateOfJoining;
        this.lastWorkingDate = lastWorkingDate;
        this.dateOfBirth = dateOfBirth;
        this.salaryPerMonth = salaryPerMonth;
        this.salaryPerDay = salaryPerDay;
        this.emergencyContact = emergencyContact;
        this.employeeStatus = employeeStatus;
        this.aadharNumber = aadharNumber;
        this.panNumber = panNumber;
        this.bloodGroup = bloodGroup;
        this.password = password;
        this.employeeZone = employeeZone;
        this.resetToken = resetToken;
        this.tokenExpiry = tokenExpiry;
        Role = role;
        this.department = department;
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

    public LocalDate getLastWorkingDate() {
        return lastWorkingDate;
    }

    public void setLastWorkingDate(LocalDate lastWorkingDate) {
        this.lastWorkingDate = lastWorkingDate;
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

    public BigDecimal getSalaryPerDay() {
        return salaryPerDay;
    }

    public void setSalaryPerDay(BigDecimal salaryPerDay) {
        this.salaryPerDay = salaryPerDay;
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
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

    public EmployeeZone getEmployeeZone() {
        return employeeZone;
    }

    public void setEmployeeZone(EmployeeZone employeeZone) {
        this.employeeZone = employeeZone;
    }

    public List<EmployeeSiteVist> getSiteVisits() {
        return siteVisits;
    }

    public void setSiteVisits(List<EmployeeSiteVist> siteVisits) {
        this.siteVisits = siteVisits;
    }
}