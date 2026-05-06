package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.MachineDto.MaintenanceDto.MaintenanceRequest;
import com.nagpurproperty.NagpurProperty.DTO.MachineDto.MaintenanceDto.MaintenanceResponse;
import com.nagpurproperty.NagpurProperty.DTO.MachineDto.MaintenanceDto.MaintenanceStatusRequest;
import com.nagpurproperty.NagpurProperty.Entity.AddMachine;
import com.nagpurproperty.NagpurProperty.Entity.Maintenance;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.MachineUsageType;
import com.nagpurproperty.NagpurProperty.Repository.AddMachineRepository;
import com.nagpurproperty.NagpurProperty.Repository.MaintenanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@Service
public class MaintenanceService {

//    @Autowired
//    private FileService fileService;

    @Autowired
    private FirebaseStorageService firebaseStorageService;

    private final MaintenanceRepository maintenanceRepository;
    private final AddMachineRepository machineRepository;

    public MaintenanceService(MaintenanceRepository maintenanceRepository,AddMachineRepository machineRepositor) {
        this.maintenanceRepository = maintenanceRepository;
        this.machineRepository=machineRepositor;
    }
    public Maintenance createMaintenance(
            Long machineId,
            Double triggerValue,
            MachineUsageType usageType,
            LocalDate serviceDate,
            String status,
            MultipartFile billimage
    ) throws IOException {

        AddMachine machine = machineRepository.findById(machineId)
                .orElseThrow(() -> new RuntimeException("Machine not found"));

        boolean exists = maintenanceRepository
                .existsByMachine_IdAndTriggerValue(machineId, triggerValue);

        if (exists) {
            throw new RuntimeException("Maintenance already exists for this value");
        }

        Maintenance maintenance = new Maintenance();
        maintenance.setMachine(machine);
        maintenance.setTriggerValue(triggerValue);
        maintenance.setUsageType(usageType);
        maintenance.setServiceDate(serviceDate != null ? serviceDate : LocalDate.now());
        maintenance.setStatus(status != null ? status : "PENDING");

        if (billimage != null && !billimage.isEmpty()) {
            maintenance.setBillimage(firebaseStorageService.uploadFile(billimage));
        }

        return maintenanceRepository.save(maintenance);
    }


    public List<MaintenanceResponse> getByMachine(Long machineId) {

        return maintenanceRepository
                .findByMachine_IdOrderByTriggerValueAsc(machineId)
                .stream()
                .map(m -> {

                    MaintenanceResponse r = new MaintenanceResponse();
                    r.setId(m.getId());
                    r.setMachineId(m.getMachine().getId());
                    r.setMachineName(m.getMachine().getMachineName());
                    r.setUsageType(m.getUsageType());
                    r.setTriggerValue(m.getTriggerValue());
                    r.setServiceDate(m.getServiceDate());
                    r.setStatus(m.getStatus());
                   // r.setBillimage(m.getBillimage());
                    r.setBillimage(firebaseStorageService.attachSignedUrls(m.getBillimage()));
                    r.setSiteEngineerName(m.getSiteEngineerName());
                    r.setDriverName(m.getDriverName());
                    r.setServiceEngineerName(m.getServiceEngineerName());
                    r.setPhoneNo(m.getPhoneNo());

                    return r;
                })
                .toList();
    }


    public Maintenance updateStatus(
            Long id,
            String status,
            MultipartFile billimage,
            String siteEngineerName,
            String driverName,
            String serviceEngineerName,
            String phoneNo
    ) throws IOException {

        Maintenance maintenance = maintenanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Maintenance not found"));

        maintenance.setStatus(status);
        maintenance.setSiteEngineerName(siteEngineerName);
        maintenance.setDriverName(driverName);
        maintenance.setServiceEngineerName(serviceEngineerName);
        maintenance.setPhoneNo(phoneNo);

        if (billimage != null && !billimage.isEmpty()) {
            maintenance.setBillimage(firebaseStorageService.uploadFile(billimage));
        }

        return maintenanceRepository.save(maintenance);
    }


    public Maintenance updateMaintenance(
            Long id,
            Long machineId,
            Double triggerValue,
            MachineUsageType usageType,
            LocalDate serviceDate,
            String status,
            MultipartFile billimage,
            String siteEngineerName,
            String driverName,
            String serviceEngineerName,
            String phoneNo
    ) throws IOException {

        Maintenance maintenance = maintenanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Maintenance not found"));

        AddMachine machine = machineRepository.findById(machineId)
                .orElseThrow(() -> new RuntimeException("Machine not found"));

        maintenance.setMachine(machine);
        maintenance.setTriggerValue(triggerValue);
        maintenance.setUsageType(usageType);
        maintenance.setServiceDate(serviceDate);
        maintenance.setStatus(status);

        maintenance.setSiteEngineerName(siteEngineerName);
        maintenance.setDriverName(driverName);
        maintenance.setServiceEngineerName(serviceEngineerName);
        maintenance.setPhoneNo(phoneNo);

        if (billimage != null && !billimage.isEmpty()) {
            maintenance.setBillimage(firebaseStorageService.uploadFile(billimage));
        }

        return maintenanceRepository.save(maintenance);
    }

    public MaintenanceResponse getMaintenanceResponseById(Long id) {

        Maintenance maintenance = maintenanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Maintenance not found"));

        MaintenanceResponse response = new MaintenanceResponse();
        response.setId(maintenance.getId());
        response.setMachineId(maintenance.getMachine().getId());
        response.setMachineName(maintenance.getMachine().getMachineName());
        response.setTriggerValue(maintenance.getTriggerValue());
        response.setUsageType(maintenance.getUsageType());
        response.setServiceDate(maintenance.getServiceDate());
        response.setStatus(maintenance.getStatus());
      //  response.setBillimage(maintenance.getBillimage());
        response.setBillimage(firebaseStorageService.attachSignedUrls(maintenance.getBillimage()));

        return response;
    }

}
