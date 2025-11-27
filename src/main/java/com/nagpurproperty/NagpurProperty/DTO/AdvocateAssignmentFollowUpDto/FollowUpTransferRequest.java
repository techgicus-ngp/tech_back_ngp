package com.nagpurproperty.NagpurProperty.DTO.AdvocateAssignmentFollowUpDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.FollowupTransferType;

import java.util.List;

public class FollowUpTransferRequest {
    private List<Long> followupIds;   // one or many follow-ups
    private Long fromEmployeeId;
    private Long toEmployeeId;

    private FollowupTransferType transferType;
    private String reason;


    public Long getFromEmployeeId() {
        return fromEmployeeId;
    }

    public void setFromEmployeeId(Long fromEmployeeId) {
        this.fromEmployeeId = fromEmployeeId;
    }

    public List<Long> getFollowupIds() {
        return followupIds;
    }

    public void setFollowupIds(List<Long> followupIds) {
        this.followupIds = followupIds;
    }

    public Long getToEmployeeId() {
        return toEmployeeId;
    }

    public void setToEmployeeId(Long toEmployeeId) {
        this.toEmployeeId = toEmployeeId;
    }

    public FollowupTransferType getTransferType() {
        return transferType;
    }

    public void setTransferType(FollowupTransferType transferType) {
        this.transferType = transferType;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
