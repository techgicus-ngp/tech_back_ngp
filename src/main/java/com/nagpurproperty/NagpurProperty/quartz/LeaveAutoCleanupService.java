package com.nagpurproperty.NagpurProperty.quartz;

import com.nagpurproperty.NagpurProperty.Entity.LeaveRequest;
import com.nagpurproperty.NagpurProperty.Repository.LeaveRequestRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class LeaveAutoCleanupService {

    private final LeaveRequestRepository leaveRequestRepository;

    // Runs every day at midnight
    @Scheduled(cron = "0 0 0 * * *", zone = "Asia/Kolkata")
    public void autoCancelPastPendingLeaves() {
        LocalDate today = LocalDate.now(ZoneId.of("Asia/Kolkata"));

        List<LeaveRequest> pastPending = leaveRequestRepository
                .findPastPendingLeaves(today);

        if (pastPending.isEmpty()) {
            log.info("Auto cancel job: No past pending leaves found.");
            return;
        }

        pastPending.forEach(leave -> {
            leave.setLeaveStatus(LeaveRequest.LeaveStatus.CANCELLED);
            leave.setReviewRemark(
                    "Auto cancelled — leave date passed without review."
            );
            leave.setReviewedAt(LocalDateTime.now(ZoneId.of("Asia/Kolkata")));
        });

        leaveRequestRepository.saveAll(pastPending);
        log.info("Auto cancelled {} past pending leave requests.", pastPending.size());
    }
}