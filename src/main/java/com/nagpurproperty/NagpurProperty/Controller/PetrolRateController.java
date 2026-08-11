package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.Entity.PetrolRateHistory;
import com.nagpurproperty.NagpurProperty.Service.PetrolRateService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/petrol-rate/per-km")
@RequiredArgsConstructor
public class PetrolRateController {

    private final PetrolRateService petrolRateService;

    // Get current rate
    @GetMapping("/current/rate")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPERENGINEER')")
    public ResponseEntity<BigDecimal> getCurrentRatePerKm() {
        return ResponseEntity.ok(petrolRateService.getCurrentRatePerKm());
    }

    // Update rate
    @PostMapping("/rate")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PetrolRateHistory> updateRatePerKm(
            @RequestParam BigDecimal newPetrolRatePerKm,
            @RequestParam String remark,
            @RequestHeader("username") String changedBy) {

        return ResponseEntity.ok(
                petrolRateService.updatePetrolRatePerKm(
                        newPetrolRatePerKm,
                        changedBy,
                        remark));
    }

    // View full history
    @GetMapping("/rate/history")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPERENGINEER')")
    public ResponseEntity<List<PetrolRateHistory>> getPerKmRateHistory() {
        return ResponseEntity.ok(petrolRateService.getPerKmRateHistory());
    }
}
