package com.nagpurproperty.NagpurProperty.DTO.trackingDto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
public class SessionResponse {    private Long sessionId;
    private LocalDate date;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Double totalDistanceKm;
    private Integer pointCount;
    private String status;
    private String encodedPolyline;

}
