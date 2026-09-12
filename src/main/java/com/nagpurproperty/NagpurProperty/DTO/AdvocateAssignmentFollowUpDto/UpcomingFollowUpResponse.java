package com.nagpurproperty.NagpurProperty.DTO.AdvocateAssignmentFollowUpDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.WorkStatus;

import java.time.LocalDate;

public class UpcomingFollowUpResponse {

    private Long assignmentId;
    private Long followUpId;
    private Long advocateId;
    private String advocateName;
    private Long employeeId;
    private String employeeName;
    private String workDescription;
    private LocalDate previousFollowUpDate;
    private LocalDate upcomingFollowUpDate;
    private String previousFollowUpRemark;
    private String previousFollowUpOutcome;
    private WorkStatus status;
    private String img;


    public Long getAssignmentId() {
        return assignmentId;
    }

    public void setAssignmentId(Long assignmentId) {
        this.assignmentId = assignmentId;
    }

    public Long getFollowUpId() {
        return followUpId;
    }

    public void setFollowUpId(Long followUpId) {
        this.followUpId = followUpId;
    }

    public Long getAdvocateId() {
        return advocateId;
    }

    public void setAdvocateId(Long advocateId) {
        this.advocateId = advocateId;
    }

    public String getAdvocateName() {
        return advocateName;
    }

    public void setAdvocateName(String advocateName) {
        this.advocateName = advocateName;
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

    public String getWorkDescription() {
        return workDescription;
    }

    public void setWorkDescription(String workDescription) {
        this.workDescription = workDescription;
    }

    public LocalDate getPreviousFollowUpDate() {
        return previousFollowUpDate;
    }

    public void setPreviousFollowUpDate(LocalDate previousFollowUpDate) {
        this.previousFollowUpDate = previousFollowUpDate;
    }

    public LocalDate getUpcomingFollowUpDate() {
        return upcomingFollowUpDate;
    }

    public void setUpcomingFollowUpDate(LocalDate upcomingFollowUpDate) {
        this.upcomingFollowUpDate = upcomingFollowUpDate;
    }

    public WorkStatus getStatus() {
        return status;
    }

    public void setStatus(WorkStatus status) {
        this.status = status;
    }

    public String getPreviousFollowUpRemark() {
        return previousFollowUpRemark;
    }

    public void setPreviousFollowUpRemark(String previousFollowUpRemark) {
        this.previousFollowUpRemark = previousFollowUpRemark;
    }

    public String getPreviousFollowUpOutcome() {
        return previousFollowUpOutcome;
    }

    public void setPreviousFollowUpOutcome(String previousFollowUpOutcome) {
        this.previousFollowUpOutcome = previousFollowUpOutcome;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }
}
