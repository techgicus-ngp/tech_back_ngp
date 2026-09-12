package com.nagpurproperty.NagpurProperty.DTO.EmployeeSiteVisitDto;

import java.time.LocalDate;
import java.time.LocalTime;

public class EmployeeSiteVisitResponseDto {

    private Long empSiteVistId;

    private String siteName;

    private String siteImg;

    private String remark;

    private LocalDate date;

    private LocalTime time;

    private Long employeeId;

    private String employeeName;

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

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }
}