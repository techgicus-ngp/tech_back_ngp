package com.nagpurproperty.NagpurProperty.DTO.trackingDto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;


@Data
@Builder
public class LiveEmployeeDto {
    private Long userId;
    private String name;
    private Double lat;
    private Double lng;
    private LocalDateTime lastUpdate;
    private Double speed;
    private Integer batteryLevel;
    private Long sessionId;

}
