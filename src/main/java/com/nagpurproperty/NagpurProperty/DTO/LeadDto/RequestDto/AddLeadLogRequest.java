package com.nagpurproperty.NagpurProperty.DTO.LeadDto.RequestDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.FollowUpType;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.LeadStatus;

import java.time.LocalDate;
import java.time.LocalTime;

public class AddLeadLogRequest {
    private LocalDate logDate;
    private LeadStatus status;
    private String remark;
    private LocalDate nextFollowUpDate;
    private LocalTime nextFollowUpTime;
    private FollowUpType followUpType;

    public LocalDate getLogDate() {
        return logDate;
    }

    public void setLogDate(LocalDate logDate) {
        this.logDate = logDate;
    }

    public LeadStatus getStatus() {
        return status;
    }

    public void setStatus(LeadStatus status) {
        this.status = status;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public LocalDate getNextFollowUpDate() {
        return nextFollowUpDate;
    }

    public void setNextFollowUpDate(LocalDate nextFollowUpDate) {
        this.nextFollowUpDate = nextFollowUpDate;
    }

    public LocalTime getNextFollowUpTime() {
        return nextFollowUpTime;
    }

    public void setNextFollowUpTime(LocalTime nextFollowUpTime) {
        this.nextFollowUpTime = nextFollowUpTime;
    }

    public FollowUpType getFollowUpType() {
        return followUpType;
    }

    public void setFollowUpType(FollowUpType followUpType) {
        this.followUpType = followUpType;
    }
}
