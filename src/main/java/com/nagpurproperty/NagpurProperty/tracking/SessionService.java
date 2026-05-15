package com.nagpurproperty.NagpurProperty.tracking;

import com.nagpurproperty.NagpurProperty.Entity.LocationPoint;
import com.nagpurproperty.NagpurProperty.Entity.TrackingSession;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TrackingSessionStatus;
import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
import com.nagpurproperty.NagpurProperty.Repository.LocationPointRepository;
import com.nagpurproperty.NagpurProperty.Repository.TrackingSessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SessionService {

    private final TrackingSessionRepository sessionRepository;
    private final LocationPointRepository locationPointRepository;

    @Transactional
    public TrackingSession endSession(Long sessionId, TrackingSessionStatus closeReason) {
        TrackingSession session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new ResourceNotFoundException("Session not found"));

        if (session.getStatus() != TrackingSessionStatus.ACTIVE) {
            return session;  // पहले से बंद है
        }

        session.setEndTime(LocalDateTime.now());
        session.setStatus(closeReason);

        // सभी points लाओ और distance + polyline बनाओ
        List<LocationPoint> points = locationPointRepository
                .findBySessionIdOrderByCapturedAt(sessionId);

        if (points.size() >= 2) {
            double totalKm = 0;
            for (int i = 1; i < points.size(); i++) {
                LocationPoint prev = points.get(i - 1);
                LocationPoint curr = points.get(i);
                totalKm += DistanceCalculator.haversineKm(
                        prev.getLat(), prev.getLng(),
                        curr.getLat(), curr.getLng()
                );
            }
            session.setTotalDistanceKm(Math.round(totalKm * 100.0) / 100.0);
        }

        session.setPointCount(points.size());
        session.setEncodedPolyline(PolylineEncoder.encode(points));

        return sessionRepository.save(session);
    }


}
