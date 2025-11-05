package com.nagpurproperty.NagpurProperty.DTO.LeadDto.ResponseDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.FollowUpType;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.LeadStatus;

import java.time.LocalDate;
import java.time.LocalTime;

public class LeadLogResponse {
    private Long id;
    private LocalDate logDate;
    private LeadStatus status;
    private String remark;
    private LocalDate nextFollowUpDate;
    private LocalTime nextFollowUpTime;
    private FollowUpType nextFollowUpType;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public FollowUpType getNextFollowUpType() {
        return nextFollowUpType;
    }

    public void setNextFollowUpType(FollowUpType nextFollowUpType) {
        this.nextFollowUpType = nextFollowUpType;
    }
}
