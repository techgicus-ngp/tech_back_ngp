package com.nagpurproperty.NagpurProperty.DTO.LeadDto.ResponseDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.LeadCreatorType;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.LeadPriority;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.LeadStatus;

import java.time.LocalDate;
import java.util.List;

public class LeadResponse {
    private Long id;

    private String name;
    private String phone;
    private String city;
    private LocalDate date;
    private String area;
    private String budget;
    private String executedName;
    private LeadStatus status;
    private String leadStatus; // online/offline
    private String remark;
    private String siteName;

    private String socialMediaName;

    private Long creatorId;

    private LeadCreatorType creatorType;

    private LeadPriority leadPriority;

    List<LeadLogResponse> leadLogResponses;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getSocialMediaName() {
        return socialMediaName;
    }

    public void setSocialMediaName(String socialMediaName) {
        this.socialMediaName = socialMediaName;
    }

    public Long getCreatorId() {
        return creatorId;
    }

    public void setCreatorId(Long creatorId) {
        this.creatorId = creatorId;
    }

    public LeadCreatorType getCreatorType() {
        return creatorType;
    }

    public void setCreatorType(LeadCreatorType creatorType) {
        this.creatorType = creatorType;
    }

    public LeadPriority getLeadPriority() {
        return leadPriority;
    }

    public void setLeadPriority(LeadPriority leadPriority) {
        this.leadPriority = leadPriority;
    }

    public List<LeadLogResponse> getLeadLogResponses() {
        return leadLogResponses;
    }

    public void setLeadLogResponses(List<LeadLogResponse> leadLogResponses) {
        this.leadLogResponses = leadLogResponses;
    }
}
