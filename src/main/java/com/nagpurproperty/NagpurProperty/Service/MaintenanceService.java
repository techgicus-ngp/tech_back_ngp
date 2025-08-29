package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.Entity.Maintenance;
import com.nagpurproperty.NagpurProperty.Repository.MaintenanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MaintenanceService {

    private final MaintenanceRepository maintenanceRepository;

    public MaintenanceService(MaintenanceRepository maintenanceRepository) {
        this.maintenanceRepository = maintenanceRepository;
    }

    public Maintenance createMaintenance(Maintenance maintenance) {
        return maintenanceRepository.save(maintenance);
    }

    public List<Maintenance> getAllMaintenances() {
        return maintenanceRepository.findAll();
    }

    public Maintenance getMaintenanceById(Long id) {
        return maintenanceRepository.findById(id).orElseThrow(() -> new RuntimeException("Maintenance not found"));
    }

    public Maintenance updateMaintenance(Long id, Maintenance updatedMaintenance) {
        Maintenance existing = getMaintenanceById(id);
        existing.setMachineName(updatedMaintenance.getMachineName());
        existing.setServiceType(updatedMaintenance.getServiceType());
        existing.setDescription(updatedMaintenance.getDescription());
        existing.setScheduledDate(updatedMaintenance.getScheduledDate());
        existing.setCost(updatedMaintenance.getCost());
        existing.setTechnicianName(updatedMaintenance.getTechnicianName());
        return maintenanceRepository.save(existing);
    }

    public void deleteMaintenance(Long id) {
        maintenanceRepository.deleteById(id);
    }
}
