package com.nagpurproperty.NagpurProperty.DTO.LeadDto.RequestDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.LeadStatus;

import java.time.LocalDate;

public class LeadLogResponseDto {

    private LocalDate logDate;
    private LeadStatus status;
    private String remark;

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
}
