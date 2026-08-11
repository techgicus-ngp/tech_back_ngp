package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.EngineerLeaveDto.*;
import com.nagpurproperty.NagpurProperty.Entity.LeaveRequest;
import com.nagpurproperty.NagpurProperty.Service.LeaveRequestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class LeaveRequestController {

    private final LeaveRequestService leaveRequestService;

    // ── Engineer — Submit leave request ──
    @PostMapping("/engineer/{engineerId}/leave")
    @PreAuthorize("hasRole('Engineer')")
    public ResponseEntity<LeaveRequestResponse> submitLeave(
            @PathVariable("engineerId") Long engineerId,
            @Valid @RequestBody LeaveRequestDto dto
    ) {
        return ResponseEntity.ok(
                leaveRequestService.submitLeaveRequest(dto, engineerId)
        );
    }

    // ── Engineer — View own leave requests ──
    @GetMapping("/engineer/{engineerId}/leave")
    @PreAuthorize("hasAnyRole('Admin','SuperEngineer','Engineer')")
    public ResponseEntity<PaginatedResponse<LeaveRequestResponse>> getMyLeaves(
            @PathVariable("engineerId") Long engineerId,
            @RequestParam(defaultValue = "0")  int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(
                leaveRequestService.getMyLeaveRequests(engineerId, page, size)
        );
    }


    // GET /api/all/leave
    // GET /api/all/leave?status=PENDING
    @GetMapping("/all/leave")
    @PreAuthorize("hasAnyRole('Admin','SuperEngineer')")
    public ResponseEntity<PaginatedResponse<EngineerLeavesSummaryResponse>> getAllLeaves(
            @RequestParam(required = false) Long engineerId,
            @RequestParam(required = false) LeaveRequest.LeaveStatus status,
            @RequestParam(required = false) Integer month,
            @RequestParam(required = false) Integer year,
            @RequestParam(defaultValue = "0")  int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        LocalDate now = LocalDate.now(ZoneId.of("Asia/Kolkata"));
        int targetMonth = (month != null) ? month : now.getMonthValue();
        int targetYear  = (year  != null) ? year  : now.getYear();

        return ResponseEntity.ok(
                leaveRequestService.getAllLeaveRequests(
                        engineerId, status, targetMonth, targetYear, page, size)
        );
    }

    // ── Admin/Super Engineer — Approve or Reject leave ──
    @PutMapping("/leave/{leaveRequestId}/review")
    @PreAuthorize("hasAnyRole('Admin','SuperEngineer')")
    public ResponseEntity<LeaveRequestResponse> reviewLeave(
            @PathVariable Long leaveRequestId,
            @RequestParam("reviewerId") Long reviewerId,
            @RequestParam("reviewerRole") String reviewerRole,
            @Valid @RequestBody LeaveReviewDto dto
    ) {
        return ResponseEntity.ok(
                leaveRequestService.reviewLeaveRequest(leaveRequestId, dto, reviewerId,reviewerRole)
        );
    }

    // ── Engineer — Get leave balance for current month ──
    @GetMapping("/engineer/{engineerId}/leave/balance/current-month")
    @PreAuthorize("hasAnyRole('Admin','SuperEngineer','Engineer')")
    public ResponseEntity<LeaveBalanceResponse> getLeaveBalanceOfCurrentMonth(
            @PathVariable("engineerId") Long engineerId

    ) {
        return ResponseEntity.ok(
                leaveRequestService.getLeaveBalanceOfCurrentMonth(engineerId)
        );
    }
}
