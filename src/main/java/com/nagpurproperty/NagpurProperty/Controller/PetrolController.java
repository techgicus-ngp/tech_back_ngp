package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.TravelDto.AllEngineerPetrolSummaryDto;
import com.nagpurproperty.NagpurProperty.DTO.TravelDto.CompanyPetrolSpendDto;
import com.nagpurproperty.NagpurProperty.DTO.TravelDto.EngineerMonthlyTravelSummary;
import com.nagpurproperty.NagpurProperty.Service.PetrolService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/petrol")
@RequiredArgsConstructor
public class PetrolController {

    private final PetrolService petrolService;

    // Single engineer monthly travel log
    @GetMapping("/engineer/{engineerId}/log")
    @PreAuthorize("hasAnyRole('Admin', 'SuperEngineer')")
    public ResponseEntity<EngineerMonthlyTravelSummary> getEngineerTravelLog(
            @PathVariable Long engineerId,
            @RequestParam int month,
            @RequestParam int year) {

        return ResponseEntity.ok(
                petrolService.getEngineerMonthlyTravelLog(engineerId, month, year));
    }

    // All engineers petrol summary
    @GetMapping("/summary")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPERENGINEER')")
    public ResponseEntity<List<AllEngineerPetrolSummaryDto>> getAllEngineersPetrolSummary(
            @RequestParam int month,
            @RequestParam int year) {

        return ResponseEntity.ok(
                petrolService.getAllEngineersPetrolSummary(month, year));
    }

    // Company total petrol spend
    @GetMapping("/company/spend")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPERENGINEER')")
    public ResponseEntity<CompanyPetrolSpendDto> getCompanyPetrolSpend(
            @RequestParam int month,
            @RequestParam int year) {

        return ResponseEntity.ok(
                petrolService.getCompanyPetrolSpend(month, year));
    }
}
