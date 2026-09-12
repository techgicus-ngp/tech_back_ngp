package com.nagpurproperty.NagpurProperty.DTO.trackingDto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class LocationPointDto {
    @NotNull
    private Double lat;
    @NotNull
    private Double lng;
    private Double accuracy;
    private Double speed;
    private Integer batteryLevel;
    @NotNull
    private LocalDateTime capturedAt;

}
