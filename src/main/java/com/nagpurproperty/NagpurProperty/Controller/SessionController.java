package com.nagpurproperty.NagpurProperty.Controller;


import com.nagpurproperty.NagpurProperty.Entity.TrackingSession;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TrackingSessionStatus;
import com.nagpurproperty.NagpurProperty.tracking.SessionService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/sessions")
@RequiredArgsConstructor
public class SessionController {

    private final SessionService sessionService;

    @PostMapping("/{id}/end")
    @PreAuthorize("hasAnyRole('Admin','Employee')")
    public Map<String, Object> endSession(
            @PathVariable Long id) {

        TrackingSession session = sessionService.endSession(id, TrackingSessionStatus.ENDED);

        return Map.of(
                "sessionId", session.getId(),
                "endTime", session.getEndTime(),
                "totalDistanceKm", session.getTotalDistanceKm(),
                "pointCount", session.getPointCount()
        );
    }

}
