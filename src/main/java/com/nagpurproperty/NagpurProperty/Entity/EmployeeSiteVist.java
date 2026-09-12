package com.nagpurproperty.NagpurProperty.Entity;


import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
public class EmployeeSiteVist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long empSiteVistId;

    private String siteName;
    private String siteImg;
    private String remark;
    private LocalDate date;
    private LocalTime time;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private EmployeeRegister employeeRegister;

    public Long getEmpSiteVistId() {
        return empSiteVistId;
    }

    public void setEmpSiteVistId(Long empSiteVistId) {
        this.empSiteVistId = empSiteVistId;
    }

    public String getSiteName() {
        return siteName;
    }

    public void setSiteName(String siteName) {
        this.siteName = siteName;
    }

    public String getSiteImg() {
        return siteImg;
    }

    public void setSiteImg(String siteImg) {
        this.siteImg = siteImg;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public EmployeeRegister getEmployeeRegister() {
        return employeeRegister;
    }

    public void setEmployeeRegister(EmployeeRegister employeeRegister) {
        this.employeeRegister = employeeRegister;
    }
}
