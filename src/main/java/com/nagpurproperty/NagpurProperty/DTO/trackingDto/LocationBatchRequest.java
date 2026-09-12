package com.nagpurproperty.NagpurProperty.DTO.trackingDto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Data
public class LocationBatchRequest {

    @NotNull
    private Long sessionId;

    @NotEmpty
    @Size(max = 50, message = "In one batch max 50 points")
    private List<LocationPointDto> points;

}
