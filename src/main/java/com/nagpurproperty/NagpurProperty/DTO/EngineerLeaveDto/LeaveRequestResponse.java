package com.nagpurproperty.NagpurProperty.DTO.EngineerLeaveDto;

import com.nagpurproperty.NagpurProperty.Entity.LeaveRequest;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
public class LeaveRequestResponse {

    private Long leaveRequestId;

    // Engineer info
    private Long engineerId;
    private String engineerName;
    private String phoneNo;

    // Leave details
    private LeaveRequest.LeaveType leaveType;
    private LocalDate fromDate;
    private LocalDate toDate;
    private Long totalDays;
    private String reason;

    // Status
    private LeaveRequest.LeaveStatus leaveStatus;

    // Review info
    private String reviewedByName;
    private String reviewerRole;
    private String reviewRemark;
    private LocalDateTime reviewedAt;

    private LocalDateTime createdAt;
    private String message;
}