package com.nagpurproperty.NagpurProperty.DTO.EnginnerAttendanceDto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;


@Data
public class EngineerAttendanceRequest {

    @NotNull(message = "latitude is required")
    @DecimalMin(value = "-90.0", message = "Invalid latitude")
    @DecimalMax(value = "90.0",  message = "Invalid latitude")
    private Double latitude;

    @NotNull(message = "longitude is required")
    @DecimalMin(value = "-180.0", message = "Invalid longitude")
    @DecimalMax(value = "180.0",  message = "Invalid longitude")
    private Double longitude;

    @NotBlank(message = "address is required")
    private String address;

    @NotNull(message = "Bike reading is required")
    @Positive(message = "Bike reading must be a positive number")
    private Double manualBikeReading;

    private String note;

}
