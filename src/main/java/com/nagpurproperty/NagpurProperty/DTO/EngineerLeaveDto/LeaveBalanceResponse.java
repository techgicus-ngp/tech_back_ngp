package com.nagpurproperty.NagpurProperty.DTO.EngineerLeaveDto;

import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
public class LeaveBalanceResponse {

    private Long engineerId;
    private String engineerName;
    private String month;
    private int year;

    // ── Leave quota ──
    private long monthlyQuota;        // 3
    private long leavesUsed;          // approved leaves taken
    private long leavesRemaining;     // quota - used (min 0)
    private long extraLeavesTaken;    // leaves beyond quota

    // ── Salary impact ──
    private BigDecimal salaryPerDay;
    private BigDecimal totalDeduction; // extraLeavesTaken × salaryPerDay
    private BigDecimal effectiveSalary; // salaryPerMonth - totalDeduction

    // ── Leave details ──
    private List<LeaveRequestResponse> approvedLeaves;

    private String message;
}
