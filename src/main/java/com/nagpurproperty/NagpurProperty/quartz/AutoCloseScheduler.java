package com.nagpurproperty.NagpurProperty.quartz;

import com.nagpurproperty.NagpurProperty.Entity.TrackingSession;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TrackingSessionStatus;
import com.nagpurproperty.NagpurProperty.Repository.TrackingSessionRepository;
import com.nagpurproperty.NagpurProperty.tracking.SessionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class AutoCloseScheduler {

    private final TrackingSessionRepository sessionRepository;
    private final SessionService sessionService;

    /**
     * रोज़ शाम 7 बजे चलेगा और सभी active sessions को बंद कर देगा
     */
    @Scheduled(cron = "0 0 19 * * *", zone = "Asia/Kolkata")
    public void autoCloseSessions() {
        log.info("=== Auto-close scheduler started ===");

        LocalDate today = LocalDate.now();
        List<TrackingSession> activeSessions = sessionRepository
                .findByStatusAndDate(TrackingSessionStatus.ACTIVE, today);

        log.info("Active sessions to close: {}", activeSessions.size());

        for (TrackingSession session : activeSessions) {
            try {
                sessionService.endSession(session.getId(), TrackingSessionStatus.AUTO_CLOSED);
            } catch (Exception e) {
                log.error("Failed to auto-close session {}: {}",
                        session.getId(), e.getMessage());
            }
        }

        log.info("=== Auto-close scheduler complete ===");
    }


}
