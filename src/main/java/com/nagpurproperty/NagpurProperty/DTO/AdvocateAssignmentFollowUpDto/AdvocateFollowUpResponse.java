package com.nagpurproperty.NagpurProperty.DTO.AdvocateAssignmentFollowUpDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.WorkStatus;

import java.time.LocalDate;

public class AdvocateFollowUpResponse {
    private Long advocateFollowUpId;
    private LocalDate followUpDate;
    private String remark;
    private WorkStatus status;
    private LocalDate nextFollowUpDate;
    private String outCome;
    private String img;

    public Long getAdvocateFollowUpId() {
        return advocateFollowUpId;
    }

    public void setAdvocateFollowUpId(Long advocateFollowUpId) {
        this.advocateFollowUpId = advocateFollowUpId;
    }

    public LocalDate getFollowUpDate() {
        return followUpDate;
    }

    public void setFollowUpDate(LocalDate followUpDate) {
        this.followUpDate = followUpDate;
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

    public LocalDate getNextFollowUpDate() {
        return nextFollowUpDate;
    }

    public void setNextFollowUpDate(LocalDate nextFollowUpDate) {
        this.nextFollowUpDate = nextFollowUpDate;
    }

    public String getOutCome() {
        return outCome;
    }

    public void setOutCome(String outCome) {
        this.outCome = outCome;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }
}
