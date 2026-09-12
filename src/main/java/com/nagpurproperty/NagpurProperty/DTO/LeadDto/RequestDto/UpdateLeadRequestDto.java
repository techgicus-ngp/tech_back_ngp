package com.nagpurproperty.NagpurProperty.DTO.LeadDto.RequestDto;


import com.nagpurproperty.NagpurProperty.Entity.enumeration.LeadStatus;

import java.time.LocalDate;
import java.util.List;

public class UpdateLeadRequestDto {
    private String name;
    private String phone;
    private String city;
    private LocalDate date;
    private String area;
    private String budget;
    private String executedName;
    private LeadStatus status;
    private String leadStatus;
    private String remark;
    private String siteName;
    private Long projectId;
    private String socialMediaName;
    private List<UpdateLeadLogRequestDto> leadLogs;

    public UpdateLeadRequestDto() {
    }

    public UpdateLeadRequestDto(String name, String phone, String city, LocalDate date, String area, String budget, String executedName, LeadStatus status, String leadStatus, String remark, String siteName, Long projectId, String socialMediaName, List<UpdateLeadLogRequestDto> leadLogs) {
        this.name = name;
        this.phone = phone;
        this.city = city;
        this.date = date;
        this.area = area;
        this.budget = budget;
        this.executedName = executedName;
        this.status = status;
        this.leadStatus = leadStatus;
        this.remark = remark;
        this.siteName = siteName;
        this.projectId = projectId;
        this.socialMediaName = socialMediaName;
        this.leadLogs = leadLogs;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getBudget() {
        return budget;
    }

    public void setBudget(String budget) {
        this.budget = budget;
    }

    public String getExecutedName() {
        return executedName;
    }

    public void setExecutedName(String executedName) {
        this.executedName = executedName;
    }

    public LeadStatus getStatus() {
        return status;
    }

    public void setStatus(LeadStatus status) {
        this.status = status;
    }

    public String getLeadStatus() {
        return leadStatus;
    }

    public void setLeadStatus(String leadStatus) {
        this.leadStatus = leadStatus;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getSiteName() {
        return siteName;
    }

    public void setSiteName(String siteName) {
        this.siteName = siteName;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public String getSocialMediaName() {
        return socialMediaName;
    }

    public void setSocialMediaName(String socialMediaName) {
        this.socialMediaName = socialMediaName;
    }

    public List<UpdateLeadLogRequestDto> getLeadLogs() {
        return leadLogs;
    }

    public void setLeadLogs(List<UpdateLeadLogRequestDto> leadLogs) {
        this.leadLogs = leadLogs;
    }
}