package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.EngineerLeaveDto.*;
import com.nagpurproperty.NagpurProperty.Entity.Admin;
import com.nagpurproperty.NagpurProperty.Entity.Engineer;
import com.nagpurproperty.NagpurProperty.Entity.LeaveRequest;
import com.nagpurproperty.NagpurProperty.Entity.SuperEnginner;
import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
import com.nagpurproperty.NagpurProperty.Repository.AdminRepository;
import com.nagpurproperty.NagpurProperty.Repository.EngineerRepository;
import com.nagpurproperty.NagpurProperty.Repository.LeaveRequestRepository;
import com.nagpurproperty.NagpurProperty.Repository.SuperEnginnerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class LeaveRequestService {

    private final LeaveRequestRepository leaveRequestRepository;
    private final EngineerRepository engineerRepository;
    private final AdminRepository adminRepository;
    private final SuperEnginnerRepository superEnginnerRepository;

    private static final long DEFAULT_MONTHLY_QUOTA = 3L;

    // =========================================================
    //  ENGINEER — Submit leave request
    // =========================================================
    public LeaveRequestResponse submitLeaveRequest(LeaveRequestDto dto, Long engineerId) {

        Engineer engineer = engineerRepository.findById(engineerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Engineer not found with id : " + engineerId));

        // ── Validation 1: toDate must be after or equal fromDate ──
        if (dto.getToDate().isBefore(dto.getFromDate())) {
            throw new IllegalArgumentException(
                    "To date cannot be before from date.");
        }

        // ── Validation 2: Cannot apply for past dates ──
        if (dto.getFromDate().isBefore(LocalDate.now(ZoneId.of("Asia/Kolkata")))) {
            throw new IllegalArgumentException(
                    "Cannot apply leave for past dates.");
        }

        // ── Validation 3: Check overlapping leave ──
        boolean overlapping = leaveRequestRepository.existsOverlappingLeave(
                engineerId, dto.getFromDate(), dto.getToDate()
        );
        if (overlapping) {
            throw new IllegalArgumentException(
                    "You already have a leave request for the selected dates.");
        }

        // ── Calculate total days ──
        long totalDays = ChronoUnit.DAYS.between(dto.getFromDate(), dto.getToDate()) + 1;

        // ── Build and save ──
        LeaveRequest leaveRequest = new LeaveRequest();
        leaveRequest.setEngineer(engineer);
        leaveRequest.setLeaveType(dto.getLeaveType());
        leaveRequest.setFromDate(dto.getFromDate());
        leaveRequest.setToDate(dto.getToDate());
        leaveRequest.setTotalDays(totalDays);
        leaveRequest.setReason(dto.getReason());
        // leaveStatus = PENDING set automatically in @PrePersist

        LeaveRequest saved = leaveRequestRepository.save(leaveRequest);
        log.info("Leave request submitted by engineer {} for {} to {}",
                engineerId, dto.getFromDate(), dto.getToDate());

        return mapToResponse(saved, "Leave request submitted successfully. Waiting for approval.");
    }

    // =========================================================
    //  ADMIN / SUPER ENGINEER — Review leave request
    // =========================================================
    public LeaveRequestResponse reviewLeaveRequest(Long leaveRequestId,
                                                   LeaveReviewDto dto,
                                                   Long reviewerId,
                                                   String reviewerRole) {

        LeaveRequest leaveRequest = leaveRequestRepository.findById(leaveRequestId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Leave request not found: " + leaveRequestId));

        LocalDate today = LocalDate.now(ZoneId.of("Asia/Kolkata"));

        // ── Validation: Can only review PENDING requests ──
        if (leaveRequest.getLeaveStatus() != LeaveRequest.LeaveStatus.PENDING) {
            throw new IllegalArgumentException(
                    "Leave request is already " + leaveRequest.getLeaveStatus());
        }
        // ── Validation 2: Past leave → auto cancel, cannot review ──
        if (leaveRequest.getToDate().isBefore(today)) {
            // Auto cancel it right here
            leaveRequest.setLeaveStatus(LeaveRequest.LeaveStatus.CANCELLED);
            leaveRequest.setReviewRemark(
                    "Auto cancelled — leave date has already passed.");
            leaveRequest.setReviewedAt(LocalDateTime.now(ZoneId.of("Asia/Kolkata")));
            leaveRequestRepository.save(leaveRequest);

            throw new IllegalArgumentException(
                    "This leave request has been auto cancelled as the leave date has passed.");
        }

        // ── Validation: Only APPROVED or REJECTED allowed ──
        if (dto.getLeaveStatus() == LeaveRequest.LeaveStatus.PENDING || dto.getLeaveStatus() == LeaveRequest.LeaveStatus.CANCELLED) {
            throw new IllegalArgumentException(
                    "Review status must be APPROVED or REJECTED.");
        }



        Admin reviewerAdmin = null;
        SuperEnginner reviewerSuperEnginner = null;

        if(reviewerRole.toLowerCase().equals("admin")){
            reviewerAdmin = adminRepository.findById(reviewerId)
                    .orElseThrow(()-> new ResourceNotFoundException("Admin not found with id : "+reviewerId));
        }else {
            reviewerSuperEnginner = superEnginnerRepository.findById(reviewerId)
                    .orElseThrow(()-> new ResourceNotFoundException("Super Engineer not found with id : "+reviewerId));
        }

        leaveRequest.setLeaveStatus(dto.getLeaveStatus());
        leaveRequest.setReviewedByAdmin(reviewerAdmin);
        leaveRequest.setReviewedBySuperEngineer(reviewerSuperEnginner);
        leaveRequest.setReviewRemark(dto.getReviewRemark());
        leaveRequest.setReviewedAt(LocalDateTime.now(ZoneId.of("Asia/Kolkata")));

        LeaveRequest saved = leaveRequestRepository.save(leaveRequest);
        log.info("Leave request {} {} by reviewer {}",
                leaveRequestId, dto.getLeaveStatus(), reviewerId);

        String message = dto.getLeaveStatus() == LeaveRequest.LeaveStatus.APPROVED
                ? "Leave request approved successfully."
                : "Leave request rejected.";

        return mapToResponse(saved, message);
    }

    // =========================================================
    //  ENGINEER — Get own leave requests
    // =========================================================
    public PaginatedResponse<LeaveRequestResponse> getMyLeaveRequests(Long engineerId,int page,int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());

        Page<LeaveRequest> pageResult = leaveRequestRepository
                .findByEngineer_IdOrderByCreatedAtDesc(engineerId, pageable);

        return buildPaginatedResponse(pageResult);
    }

    public PaginatedResponse<EngineerLeavesSummaryResponse> getAllLeaveRequests(
            Long engineerId,
            LeaveRequest.LeaveStatus status,
            int month,
            int year,
            int page,
            int size) {

        Pageable pageable = PageRequest.of(page, size,
                Sort.by("createdAt").descending());

        Page<LeaveRequest> pageResult = leaveRequestRepository
                .findAllWithFilters(engineerId, status, month, year, pageable);

        // Group leave requests by engineer
        Map<Long, List<LeaveRequest>> groupedByEngineer = pageResult.getContent()
                .stream()
                .collect(Collectors.groupingBy(l -> l.getEngineer().getId()));

        List<EngineerLeavesSummaryResponse> content = groupedByEngineer.entrySet()
                .stream()
                .map(entry -> buildEngineerLeavesSummary(
                        entry.getKey(), entry.getValue(), month, year))
                .toList();

        return PaginatedResponse.<EngineerLeavesSummaryResponse>builder()
                .content(content)
                .currentPage(pageResult.getNumber())
                .totalPages(pageResult.getTotalPages())
                .totalElements(pageResult.getTotalElements())
                .pageSize(pageResult.getSize())
                .isFirst(pageResult.isFirst())
                .isLast(pageResult.isLast())
                .hasNext(pageResult.hasNext())
                .hasPrevious(pageResult.hasPrevious())
                .build();
    }

    private EngineerLeavesSummaryResponse buildEngineerLeavesSummary(
            Long engineerId,
            List<LeaveRequest> requests,
            int month,
            int year) {

        Engineer engineer = requests.get(0).getEngineer();
        long quota        = DEFAULT_MONTHLY_QUOTA;

        // Only count APPROVED leaves for balance
        long leavesUsed   = leaveRequestRepository
                .countApprovedLeaveDaysInMonth(engineerId, month, year);
        long remaining    = Math.max(0, quota - leavesUsed);
        long extraLeaves  = Math.max(0, leavesUsed - quota);

        BigDecimal salaryPerDay = engineer.getSalaryPerDay() != null
                ? engineer.getSalaryPerDay() : BigDecimal.ZERO;
        BigDecimal totalDeduction = salaryPerDay
                .multiply(BigDecimal.valueOf(extraLeaves));

        // Balance message — engineer level
        String balanceMessage;
        if (extraLeaves > 0) {
            balanceMessage = "Used " + extraLeaves
                    + " extra leave(s). ₹" + totalDeduction + " will be deducted.";
        } else if (remaining == 0) {
            balanceMessage = "All " + quota + " leaves used. No deduction.";
        } else {
            balanceMessage = remaining + " leave(s) remaining out of " + quota + ".";
        }

        // Build per request impact
        // Track pending days cumulatively so second pending request
        // accounts for first pending request
        long cumulativePendingDays = 0;

        List<LeaveRequestWithImpact> leaveRequestDetails = new ArrayList<>();

        for (LeaveRequest l : requests) {

            String reviewerName = null;
            String reviewerRole = null;
            if (l.getReviewedByAdmin() !=null){
                reviewerName = l.getReviewedByAdmin().getName();
                reviewerRole = "Admin";
            } else if (l.getReviewedBySuperEngineer() !=null) {
                reviewerName = l.getReviewedBySuperEngineer().getName();
                reviewerRole = "Super Engineer";
            }

            LeaveRequestWithImpact.LeaveRequestWithImpactBuilder builder =
                    LeaveRequestWithImpact.builder()
                            .leaveRequestId(l.getId())
                            .leaveType(l.getLeaveType())
                            .fromDate(l.getFromDate())
                            .toDate(l.getToDate())
                            .totalDays(l.getTotalDays())
                            .reason(l.getReason())
                            .leaveStatus(l.getLeaveStatus())
                            .reviewedByName(reviewerName)
                            .reviewerRole(reviewerRole)
                            .reviewRemark(l.getReviewRemark())
                            .reviewedAt(l.getReviewedAt())
                            .createdAt(l.getCreatedAt());

            if (l.getLeaveStatus() == LeaveRequest.LeaveStatus.PENDING) {
                // Account for already pending requests cumulatively
                long totalIfApproved  = leavesUsed + cumulativePendingDays + l.getTotalDays();
                long afterApproval    = Math.max(0, quota - totalIfApproved);
                long extraIfApproved  = Math.max(0, totalIfApproved - quota);
                BigDecimal deduction  = salaryPerDay
                        .multiply(BigDecimal.valueOf(extraIfApproved));

//                String impactMessage;
//                if (extraIfApproved > 0) {
//                    impactMessage = "Approving will exceed quota by "
//                            + extraIfApproved + " day(s). ₹" + deduction + " will be deducted.";
//                } else if (afterApproval == 0) {
//                    impactMessage = "Approving will use all remaining leaves. No deduction.";
//                } else {
//                    impactMessage = "Engineer will have " + afterApproval
//                            + " leave(s) remaining after approval. No deduction.";
//                }

//                builder.leavesAfterApproval(afterApproval)
//                        .extraDaysIfApproved(extraIfApproved)
//                        .deductionIfApproved(deduction)
//                        .impactMessage(impactMessage);

                cumulativePendingDays += l.getTotalDays();

//            } else {
//                // APPROVED / REJECTED / CANCELLED — no impact fields
//                builder.leavesAfterApproval(null)
//                        .extraDaysIfApproved(null)
//                        .deductionIfApproved(null)
//                        .impactMessage(null);
            }

            leaveRequestDetails.add(builder.build());
        }

        return EngineerLeavesSummaryResponse.builder()
                .engineerId(engineer.getId())
                .engineerName(engineer.getName())
                .phoneNo(engineer.getPhoneNumber())
                .monthlyQuota(quota)
                .leavesUsed(leavesUsed)
                .leavesRemaining(remaining)
                .extraLeavesTaken(extraLeaves)
                .salaryPerDay(salaryPerDay)
                .totalDeduction(totalDeduction)
                .balanceMessage(balanceMessage)
                .leaveRequests(leaveRequestDetails)
                .build();
    }


        // =========================================================
//  ENGINEER — Get leave balance for a month
// =========================================================
    public LeaveBalanceResponse getLeaveBalanceOfCurrentMonth(Long engineerId) {

        LocalDate now = LocalDate.now(ZoneId.of("Asia/Kolkata"));
        int month = now.getMonthValue();
        int year = now.getYear();

        Engineer engineer = engineerRepository.findById(engineerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Engineer not found: " + engineerId));

        long leavesUsed  = leaveRequestRepository
                .countApprovedLeaveDaysInMonth(engineerId, month, year);

        long remaining   = Math.max(0, DEFAULT_MONTHLY_QUOTA - leavesUsed);
        long extraLeaves = Math.max(0, leavesUsed - DEFAULT_MONTHLY_QUOTA);
// Salary deduction
        BigDecimal salaryPerDay   = engineer.getSalaryPerDay() != null
                ? engineer.getSalaryPerDay() : BigDecimal.ZERO;

        BigDecimal totalDeduction = salaryPerDay
                .multiply(BigDecimal.valueOf(extraLeaves));

        BigDecimal effectiveSalary = engineer.getSalaryPerMonth() != null
                ? engineer.getSalaryPerMonth().subtract(totalDeduction)
                : BigDecimal.ZERO;

        // Approved leave details
        List<LeaveRequestResponse> approvedLeaves = leaveRequestRepository
                .findApprovedLeavesInMonth(engineerId, month, year)
                .stream()
                .map(l -> mapToResponse(l, null))
                .toList();

        // Build message
        String message;
        if (extraLeaves > 0) {
            message = "You have taken " + extraLeaves
                    + " extra leave(s) beyond your monthly quota. "
                    + "₹" + totalDeduction + " will be deducted from your salary.";
        } else if (remaining == 0) {
            message = "You have used all your leaves for this month.";
        } else {
            message = "You have " + remaining + " leave(s) remaining for this month.";
        }
        return LeaveBalanceResponse.builder()
                .engineerId(engineerId)
                .engineerName(engineer.getName())
                .month(Month.of(month).toString())
                .year(year)
                .monthlyQuota(DEFAULT_MONTHLY_QUOTA)
                .leavesUsed(leavesUsed)
                .leavesRemaining(remaining)
                .extraLeavesTaken(extraLeaves)
                .salaryPerDay(salaryPerDay)
                .totalDeduction(totalDeduction)
                .effectiveSalary(effectiveSalary)
                .approvedLeaves(approvedLeaves)
                .message(message)
                .build();
    }


    // =========================================================
    //  HELPER — Map entity to response
    // =========================================================
    private LeaveRequestResponse mapToResponse(LeaveRequest l, String message) {

        String reviewedByName = null;
        String reviewerRole = null;

        if (l.getReviewedByAdmin() !=null){
            reviewedByName = l.getReviewedByAdmin().getName();
            reviewerRole = "Admin";
        }
        else if (l.getReviewedBySuperEngineer() !=null){
            reviewedByName = l.getReviewedBySuperEngineer().getName();
            reviewerRole = "Super Engineer";
        }


        return LeaveRequestResponse.builder()
                .leaveRequestId(l.getId())
                .engineerId(l.getEngineer().getId())
                .engineerName(l.getEngineer().getName())
                .phoneNo(l.getEngineer().getPhoneNumber())
                .leaveType(l.getLeaveType())
                .fromDate(l.getFromDate())
                .toDate(l.getToDate())
                .totalDays(l.getTotalDays())
                .reason(l.getReason())
                .leaveStatus(l.getLeaveStatus())
                .reviewedByName(reviewedByName)
                .reviewerRole(reviewerRole)
                .reviewRemark(l.getReviewRemark())
                .reviewedAt(l.getReviewedAt())
                .createdAt(l.getCreatedAt())
                .message(message)
                .build();
    }

    // =========================================================
//  HELPER — Build paginated response
// =========================================================
    private PaginatedResponse<LeaveRequestResponse> buildPaginatedResponse(
            Page<LeaveRequest> pageResult) {

        List<LeaveRequestResponse> content = pageResult.getContent()
                .stream()
                .map(l -> mapToResponse(l, null))
                .toList();

        return PaginatedResponse.<LeaveRequestResponse>builder()
                .content(content)
                .currentPage(pageResult.getNumber())
                .totalPages(pageResult.getTotalPages())
                .totalElements(pageResult.getTotalElements())
                .pageSize(pageResult.getSize())
                .isFirst(pageResult.isFirst())
                .isLast(pageResult.isLast())
                .hasNext(pageResult.hasNext())
                .hasPrevious(pageResult.hasPrevious())
                .build();
    }

}
