package com.nagpurproperty.NagpurProperty.tracking;

import com.nagpurproperty.NagpurProperty.DTO.trackingDto.LocationBatchRequest;
import com.nagpurproperty.NagpurProperty.DTO.trackingDto.LocationPointDto;
import com.nagpurproperty.NagpurProperty.Entity.LocationPoint;
import com.nagpurproperty.NagpurProperty.Entity.TrackingSession;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TrackingSessionStatus;
import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
import com.nagpurproperty.NagpurProperty.Repository.LocationPointRepository;
import com.nagpurproperty.NagpurProperty.Repository.TrackingSessionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.support.SessionStatus;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class LocationService {

    private final TrackingSessionRepository sessionRepository;
    private final JdbcTemplate jdbcTemplate;
    private final SimpMessagingTemplate messagingTemplate;
    private final LocationPointRepository locationPointRepository;

    private static final double MAX_ACCURACY = 100.0;  // 100m greater than accuracy is reject

    @Transactional
    public int saveBatch(Long userId, LocationBatchRequest request) {
        TrackingSession session = sessionRepository.findById(request.getSessionId())
                .orElseThrow(() -> new ResourceNotFoundException("Session not found"));

        // Validation
        if (!session.getEmployee().getEmployeeId().equals(userId)) {
            throw new ResourceNotFoundException("Unauthorized");
        }
        if (session.getStatus() != TrackingSessionStatus.ACTIVE) {
            throw new ResourceNotFoundException("Session is not active.");
        }
       // not accurate  points filter out
        List<LocationPointDto> validPoints = request.getPoints().stream()
                .filter(p -> p.getAccuracy() == null || p.getAccuracy() <= MAX_ACCURACY)
                .collect(Collectors.toList());

        log.info("Location points are : "+validPoints);

        if (validPoints.isEmpty()) return 0;

     // Bulk insert via JdbcTemplate // jdbc templated is faster than jpa
        String sql = "INSERT INTO location_points " +
                "(session_id, employee_id, lat, lng, accuracy, speed, battery_level, captured_at) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        jdbcTemplate.batchUpdate(sql, validPoints, validPoints.size(),
                (ps, point) -> {
                    ps.setLong(1, session.getId());
                    ps.setLong(2, userId);
                    ps.setDouble(3, point.getLat());
                    ps.setDouble(4, point.getLng());
                    if (point.getAccuracy() != null) ps.setDouble(5, point.getAccuracy());
                    else ps.setNull(5, java.sql.Types.DOUBLE);
                    if (point.getSpeed() != null) ps.setDouble(6, point.getSpeed());
                    else ps.setNull(6, java.sql.Types.DOUBLE);
                    if (point.getBatteryLevel() != null) ps.setInt(7, point.getBatteryLevel());
                    else ps.setNull(7, java.sql.Types.INTEGER);
                    ps.setTimestamp(8, Timestamp.valueOf(point.getCapturedAt()));
                });

        log.info("jdbc template insert");

         // Session point count is update
        session.setPointCount(session.getPointCount() + validPoints.size());
        sessionRepository.save(session);

        log.info("session update successfully");
        // Latest point को WebSocket पर broadcast करें
        LocationPointDto latest = validPoints.get(validPoints.size() - 1);
        broadcastLiveLocation(userId, session.getEmployee().getEmployeeName(), latest);

        log.info("Saved {} points for user {}", validPoints.size(), userId);
        return validPoints.size();
    }

    private void broadcastLiveLocation(Long userId, String userName, LocationPointDto point) {
        Map<String, Object> payload = Map.of(
                "userId", userId,
                "userName", userName,
                "lat", point.getLat(),
                "lng", point.getLng(),
                "speed", point.getSpeed() != null ? point.getSpeed() : 0,
                "battery", point.getBatteryLevel() != null ? point.getBatteryLevel() : 0,
                "ts", point.getCapturedAt().toString()
        );

        // Individual employee topic
        messagingTemplate.convertAndSend("/topic/live/" + userId, payload);
        // All employees topic (admin dashboard के लिए)
        messagingTemplate.convertAndSend("/topic/live/all", payload);
    }

    public Map<String, Object> getCurrentLocation(Long employeeId) {

        TrackingSession session =
                sessionRepository
                        .findTopByEmployee_EmployeeIdAndStatusOrderByStartTimeDesc(
                                employeeId,
                                TrackingSessionStatus.ACTIVE
                        )
                        .orElseThrow(() ->
                                new ResourceNotFoundException("No active session"));

        LocationPoint latest =
                locationPointRepository
                        .findTopBySessionIdOrderByCapturedAtDesc(
                                session.getId()
                        )
                        .orElseThrow(() ->
                                new ResourceNotFoundException("No location found"));

        return Map.of(
                "employeeId", employeeId,
                "sessionId", session.getId(),
                "lat", latest.getLat(),
                "lng", latest.getLng(),
                "speed", latest.getSpeed(),
                "battery", latest.getBatteryLevel(),
                "capturedAt", latest.getCapturedAt()
        );
    }

    public Map<String, Object> getHistory(
            Long employeeId,
            LocalDate date) {

        TrackingSession session =
                sessionRepository
                        .findByEmployee_EmployeeIdAndDate(
                                employeeId,
                                date
                        )
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Session not found"));

        List<LocationPoint> points =
                locationPointRepository
                        .findBySessionIdOrderByCapturedAt(
                                session.getId());


        List<Map<String, Object>> locations =
                points.stream()
                        .map(p ->
                                { Map<String,Object> locationMap = new HashMap<>();
                                  locationMap.put("lat", p.getLat());
                                  locationMap.put("lng", p.getLng());
                                  locationMap.put("capturedAt", p.getCapturedAt());
                                  locationMap.put("speed", p.getSpeed());
                                  locationMap.put("battery", p.getBatteryLevel());
                                  return locationMap;
                                }).toList();

        Map<String, Object> response = new HashMap<>();

        response.put("sessionId", session.getId());
        response.put("employeeId", employeeId);
        response.put("date", date);
        response.put("status", session.getStatus());
        response.put("totalDistanceKm", session.getTotalDistanceKm());
        response.put("pointCount", session.getPointCount());
        response.put("polyline", session.getEncodedPolyline());
        response.put("locations", locations);

        return response;
//                                Map.<String, Object>of(
//                                "lat", p.getLat(),
//                                "lng", p.getLng(),
//                                "capturedAt", p.getCapturedAt(),
//                                "speed", p.getSpeed(),
//                                "battery", p.getBatteryLevel()


//        return Map.of(
//                "sessionId", session.getId(),
//                "employeeId", employeeId,
//                "date", date,
//                "status", session.getStatus(),
//                "totalDistanceKm", session.getTotalDistanceKm(),
//                "pointCount", session.getPointCount(),
//                "polyline", session.getEncodedPolyline(),
//                "locations", locations
//        );
    }
}
