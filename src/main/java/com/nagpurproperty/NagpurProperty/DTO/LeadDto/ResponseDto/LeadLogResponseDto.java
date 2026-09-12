package com.nagpurproperty.NagpurProperty.DTO.LeadDto.ResponseDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.LeadStatus;
import jakarta.persistence.Column;

import java.time.LocalDate;

public class LeadLogResponseDto {
    private Long id;
    private LocalDate logDate;
    private LeadStatus status;
    private String remark;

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
}
