package com.nagpurproperty.NagpurProperty.DTO.AdvocateAssignmentFollowUpDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.WorkStatus;

import java.time.LocalDate;

public class PastFollowUpResponse {
    private Long assignmentId;
    private Long followUpId;
    private Long advocateId;
    private String advocateName;
    private Long handledByEmployeeId;
    private String handledByEmployeeName;
    private String workDescription;
    private LocalDate followUpDate;
    private String outcome;
    private String remark;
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

    public Long getHandledByEmployeeId() {
        return handledByEmployeeId;
    }

    public void setHandledByEmployeeId(Long handledByEmployeeId) {
        this.handledByEmployeeId = handledByEmployeeId;
    }

    public String getHandledByEmployeeName() {
        return handledByEmployeeName;
    }

    public void setHandledByEmployeeName(String handledByEmployeeName) {
        this.handledByEmployeeName = handledByEmployeeName;
    }

    public LocalDate getFollowUpDate() {
        return followUpDate;
    }

    public void setFollowUpDate(LocalDate followUpDate) {
        this.followUpDate = followUpDate;
    }

    public String getOutcome() {
        return outcome;
    }

    public void setOutcome(String outcome) {
        this.outcome = outcome;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public WorkStatus getStatus() {
        return status;
    }

    public void setStatus(WorkStatus status) {
        this.status = status;
    }

    public String getWorkDescription() {
        return workDescription;
    }

    public void setWorkDescription(String workDescription) {
        this.workDescription = workDescription;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }
}
