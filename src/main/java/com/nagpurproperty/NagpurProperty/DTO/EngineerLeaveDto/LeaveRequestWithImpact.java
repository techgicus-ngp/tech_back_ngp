package com.nagpurproperty.NagpurProperty.DTO.EngineerLeaveDto;

import com.nagpurproperty.NagpurProperty.Entity.LeaveRequest;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
public class LeaveRequestWithImpact {

    // Leave request details
    private Long leaveRequestId;
    private LeaveRequest.LeaveType leaveType;
    private LocalDate fromDate;
    private LocalDate toDate;
    private Long totalDays;
    private String reason;
    private LeaveRequest.LeaveStatus leaveStatus;
    private String reviewedByName;
    private String reviewerRole;
    private String reviewRemark;
    private LocalDateTime reviewedAt;
    private LocalDateTime createdAt;

    // Impact — only for PENDING
//    private Long leavesAfterApproval;    // null if not PENDING
//    private Long extraDaysIfApproved;    // null if not PENDING
//    private BigDecimal deductionIfApproved; // null if not PENDING
//    private String impactMessage;
}
