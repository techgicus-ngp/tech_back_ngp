package com.nagpurproperty.NagpurProperty.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.LeadCreatorType;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.LeadPriority;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.LeadStatus;
import jakarta.persistence.*;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Entity
@Table(name="jhi_lead")
public class Lead {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "lead")
    @org.hibernate.annotations.Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "lead" }, allowSetters = true)
    private List<LeadLog> leadLogs = new ArrayList<>();


    private Long creatorId;

    @Enumerated(EnumType.STRING)
    @Column(length = 100)
    private LeadCreatorType creatorType;

    @Enumerated(EnumType.STRING)
    private LeadPriority leadPriority;

    @ManyToOne
    @JoinColumn(name = "project_id")
    // @JsonBackReference
    @JsonIgnore
    private Project project;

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

    public List<LeadLog> getLeadLogs() {
        return leadLogs;
    }

    public void setLeadLogs(List<LeadLog> leadLogs) {
        this.leadLogs = leadLogs;
    }

    public String getBudget() {
        return budget;
    }

    public void setBudget(String budget) {
        this.budget = budget;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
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

    public String getSocialMediaName() {
        return socialMediaName;
    }

    public void setSocialMediaName(String socialMediaName) {
        this.socialMediaName = socialMediaName;
    }

    public LeadPriority getLeadPriority() {
        return leadPriority;
    }

    public void setLeadPriority(LeadPriority leadPriority) {
        this.leadPriority = leadPriority;
    }
}