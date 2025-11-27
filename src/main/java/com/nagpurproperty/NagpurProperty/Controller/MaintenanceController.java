package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.Entity.Maintenance;
import com.nagpurproperty.NagpurProperty.Service.MaintenanceService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/maintenance")
public class MaintenanceController {

    private final MaintenanceService maintenanceService;

    public MaintenanceController(MaintenanceService maintenanceService) {
        this.maintenanceService = maintenanceService;
    }

    @PostMapping
    @PreAuthorize("hasRole('Admin')")
    public Maintenance create(@RequestBody Maintenance maintenance) {
        return maintenanceService.createMaintenance(maintenance);
    }

    @GetMapping
    @PreAuthorize("hasRole('Admin')")
    public List<Maintenance> getAll() {
        return maintenanceService.getAllMaintenances();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('Admin')")
    public Maintenance getById(@PathVariable Long id) {
        return maintenanceService.getMaintenanceById(id);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('Admin')")
    public Maintenance update(@PathVariable Long id, @RequestBody Maintenance maintenance) {
        return maintenanceService.updateMaintenance(id, maintenance);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('Admin')")
    public void delete(@PathVariable Long id) {
        maintenanceService.deleteMaintenance(id);
    }
}
