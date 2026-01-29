package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.VehicleEntryDto.VehicleEntryRequest;
import com.nagpurproperty.NagpurProperty.Entity.VehicleEntry;
import com.nagpurproperty.NagpurProperty.Security.JwtAuthenticationFilter;
import com.nagpurproperty.NagpurProperty.Service.VehicleEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/vehicle-entries")
public class VehicleEntryController {

    @Autowired
    private VehicleEntryService vehicleEntryService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Engineer','SuperEngineer')")
    public ResponseEntity<VehicleEntry> createVehicleEntry(
            @RequestParam("vehicleNo") String vehicleNo,
            @RequestParam("poNumber") String poNumber,
            @RequestParam(value = "file", required = false) MultipartFile file
    ) throws IOException {
        String email = JwtAuthenticationFilter.CURRENT_USER;

        VehicleEntryRequest request = new VehicleEntryRequest();
        request.setVehicleNo(vehicleNo);
        request.setPoNumber(poNumber);

        VehicleEntry saved = vehicleEntryService.createVehicleEntry(request, email, file);
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin', 'Engineer','Head','SuperEngineer')")
    public ResponseEntity<List<VehicleEntry>> getAllVehicleEntries() {
        return ResponseEntity.ok(vehicleEntryService.getAllVehicleEntries());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Engineer','SuperEngineer')")
    public ResponseEntity<String> deleteVehicleEntry(@PathVariable Long id) {
        vehicleEntryService.deleteVehicleEntry(id);
        return ResponseEntity.ok("Vehicle entry deleted successfully.");
    }

}
