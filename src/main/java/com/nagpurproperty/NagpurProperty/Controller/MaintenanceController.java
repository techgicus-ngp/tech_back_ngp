package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.MachineDto.MaintenanceDto.MaintenanceRequest;
import com.nagpurproperty.NagpurProperty.DTO.MachineDto.MaintenanceDto.MaintenanceResponse;
import com.nagpurproperty.NagpurProperty.DTO.MachineDto.MaintenanceDto.MaintenanceStatusRequest;
import com.nagpurproperty.NagpurProperty.Entity.Maintenance;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.MachineUsageType;
import com.nagpurproperty.NagpurProperty.Repository.MaintenanceRepository;
import com.nagpurproperty.NagpurProperty.Service.MaintenanceService;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/maintenance")
public class MaintenanceController {

    private final MaintenanceService maintenanceService;

    @Autowired
    private MaintenanceRepository maintenanceRepository;

    public MaintenanceController(MaintenanceService maintenanceService) {
        this.maintenanceService = maintenanceService;
    }


    @PostMapping("/add")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
    public ResponseEntity<Maintenance> createMaintenance(
            @RequestParam Long machineId,
            @RequestParam Double triggerValue,
            @RequestParam MachineUsageType usageType,
            @RequestParam(required = false) String serviceDate,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) MultipartFile billimage
    ) throws IOException {

        return ResponseEntity.ok(
                maintenanceService.createMaintenance(
                        machineId,
                        triggerValue,
                        usageType,
                        serviceDate != null ? LocalDate.parse(serviceDate) : null,
                        status,
                        billimage
                )
        );
    }


    @GetMapping("/by-machine/{machineId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
    public ResponseEntity<List<MaintenanceResponse>> getMaintenance(
            @PathVariable Long machineId) {

        return ResponseEntity.ok(
                maintenanceService.getByMachine(machineId)
        );
    }
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
    public ResponseEntity<MaintenanceResponse> getMaintenanceById(@PathVariable Long id) {

        return ResponseEntity.ok(
                maintenanceService.getMaintenanceResponseById(id)
        );
    }


    @PutMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer')")
    public ResponseEntity<Maintenance> updateStatus(
            @PathVariable Long id,
            @RequestParam String status,
            @RequestParam(required = false) MultipartFile billimage,
            @RequestParam String siteEngineerName,
            @RequestParam String driverName,
            @RequestParam String serviceEngineerName,
            @RequestParam String phoneNo
    ) throws IOException {

        return ResponseEntity.ok(
                maintenanceService.updateStatus(
                        id,
                        status,
                        billimage,
                        siteEngineerName,
                        driverName,
                        serviceEngineerName,
                        phoneNo
                )
        );
    }

    @PutMapping("/update/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer')")
    public ResponseEntity<Maintenance> updateMaintenance(
            @PathVariable Long id,
            @RequestParam Long machineId,
            @RequestParam Double triggerValue,
            @RequestParam MachineUsageType usageType,
            @RequestParam String serviceDate,
            @RequestParam String status,
            @RequestParam(required = false) MultipartFile billimage,
            @RequestParam String siteEngineerName,
            @RequestParam String driverName,
            @RequestParam String serviceEngineerName,
            @RequestParam String phoneNo
    ) throws IOException {

        return ResponseEntity.ok(
                maintenanceService.updateMaintenance(
                        id,
                        machineId,
                        triggerValue,
                        usageType,
                        LocalDate.parse(serviceDate),
                        status,
                        billimage,
                        siteEngineerName,
                        driverName,
                        serviceEngineerName,
                        phoneNo
                )
        );
    }



    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<Void> deleteMaintenance(@PathVariable Long id) {

        maintenanceRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }



}
