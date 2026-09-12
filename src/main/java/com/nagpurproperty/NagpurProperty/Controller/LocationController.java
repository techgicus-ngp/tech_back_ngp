package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.trackingDto.LocationBatchRequest;
import com.nagpurproperty.NagpurProperty.Security.MyUserDetails;
import com.nagpurproperty.NagpurProperty.tracking.LocationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/locations")
@Slf4j
public class LocationController {

    private final LocationService locationService;

    @PostMapping("/batch")
    @PreAuthorize("hasAnyRole('Admin','Employee')")
    public Map<String, Object> uploadBatch(
            Authentication authentication,
            @Valid @RequestBody LocationBatchRequest request) {

        MyUserDetails myUserDetails = (MyUserDetails) authentication.getPrincipal();
        Long userId = myUserDetails.getId();

        log.info("User Id : "+userId);

        int accepted = locationService.saveBatch(userId, request);

        return Map.of(
                "accepted", accepted,
                "total", request.getPoints().size()
        );
    }

    @GetMapping("/live/{employeeId}")
    @PreAuthorize("hasAnyRole('Admin','Employee')")
    public Map<String, Object> getLiveLocation(
            @PathVariable Long employeeId) {

        return locationService.getCurrentLocation(employeeId);
    }

    @GetMapping("/history")
    @PreAuthorize("hasAnyRole('Admin','Employee')")
    public Map<String, Object> getHistory(
            @RequestParam Long employeeId,
            @RequestParam String date) {

        return locationService.getHistory(
                employeeId,
                LocalDate.parse(date)
        );
    }

}
