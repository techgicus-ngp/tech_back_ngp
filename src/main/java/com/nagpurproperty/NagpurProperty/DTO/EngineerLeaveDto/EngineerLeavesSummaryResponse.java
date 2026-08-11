package com.nagpurproperty.NagpurProperty.DTO.EngineerLeaveDto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

// Wrap all requests of same engineer together
@Data
@Builder
public class EngineerLeavesSummaryResponse {

    // Engineer info
    private Long engineerId;
    private String engineerName;
    private String phoneNo;

    // Monthly balance — engineer level
    private long monthlyQuota;
    private long leavesUsed;        // approved only
    private long leavesRemaining;
    private long extraLeavesTaken;
    private BigDecimal salaryPerDay;
    private BigDecimal totalDeduction;
    private String balanceMessage;

    // All leave requests for this engineer
    private List<LeaveRequestWithImpact> leaveRequests;
}
