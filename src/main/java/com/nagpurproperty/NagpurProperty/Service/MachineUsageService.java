package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.MachineDto.fuelDto.DailyUsageRequest;
import com.nagpurproperty.NagpurProperty.DTO.MachineDto.fuelDto.DailyUsageResponse;
import com.nagpurproperty.NagpurProperty.DTO.MachineDto.fuelDto.UpdateDailyUsageRequest;
import com.nagpurproperty.NagpurProperty.Entity.AddMachine;
import com.nagpurproperty.NagpurProperty.Entity.MachineDailyUsage;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.MachineUsageType;
import com.nagpurproperty.NagpurProperty.Repository.AddMachineRepository;
import com.nagpurproperty.NagpurProperty.Repository.MachineDailyUsageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class MachineUsageService {

    @Autowired
    private AddMachineRepository machineRepository;

    @Autowired
    private MachineDailyUsageRepository usageRepository;

    public DailyUsageResponse addDailyUsage(DailyUsageRequest request) {

        AddMachine machine = machineRepository.findById(request.getMachineId())
                .orElseThrow(() -> new RuntimeException("Machine not found"));

        double totalFuel = machine.getCurrentFuel() + request.getFuelAdded();
        double fuelUsed;
        String workDone;

        if (machine.getUsageType() == MachineUsageType.PER_KM) {
            fuelUsed = request.getKmRun() / machine.getKmPerLiter();
            workDone = request.getKmRun() + " KM";
        } else {
            fuelUsed = request.getHoursWorked() * machine.getLiterPerHour();
            workDone = request.getHoursWorked() + " HR";
        }

        if (fuelUsed > totalFuel) {
            throw new RuntimeException("Not enough fuel available");
        }

        double remainingFuel = totalFuel - fuelUsed;

        machine.setCurrentFuel(remainingFuel);
        machineRepository.save(machine);

        MachineDailyUsage usage = new MachineDailyUsage();
        usage.setMachine(machine);
        usage.setDate(LocalDate.now());
        usage.setFuelAdded(request.getFuelAdded());
        usage.setKmRun(request.getKmRun());
        usage.setHoursWorked(request.getHoursWorked());
        usage.setFuelUsed(fuelUsed);
        usage.setRemainingFuel(remainingFuel);
        usageRepository.save(usage);

        DailyUsageResponse response = new DailyUsageResponse();
        response.setId(usage.getId());
        response.setDate(usage.getDate());
        response.setFuelAdded(request.getFuelAdded());
        response.setWorkDone(workDone);
        response.setFuelUsed(fuelUsed);
        response.setRemainingFuel(remainingFuel);

        return response;
    }
    public List<DailyUsageResponse> getAllUsage() {

        return usageRepository.findAll().stream().map(usage -> {

            DailyUsageResponse response = new DailyUsageResponse();
            response.setId(usage.getId());
            response.setDate(usage.getDate());
            response.setFuelAdded(usage.getFuelAdded());
            response.setFuelUsed(usage.getFuelUsed());
            response.setRemainingFuel(usage.getRemainingFuel());

            response.setCurrentFuel(usage.getMachine().getCurrentFuel());

            if (usage.getKmRun() != null) {
                response.setWorkDone(usage.getKmRun() + " KM");
            } else {
                response.setWorkDone(usage.getHoursWorked() + " HR");
            }

            return response;
        }).toList();
    }

    public DailyUsageResponse getUsageById(Long id) {

        MachineDailyUsage usage = usageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usage not found"));

        DailyUsageResponse response = new DailyUsageResponse();
        response.setId(usage.getId());
        response.setDate(usage.getDate());
        response.setFuelAdded(usage.getFuelAdded());
        response.setFuelUsed(usage.getFuelUsed());
        response.setRemainingFuel(usage.getRemainingFuel());
        response.setKmRun(usage.getKmRun());
        response.setHoursWorked(usage.getHoursWorked());
//
//        if (usage.getKmRun() != null) {
//            response.setWorkDone(usage.getKmRun() + " KM");
//        } else {
//            response.setWorkDone(usage.getHoursWorked() + " HR");
//        }

        return response;
    }

    public DailyUsageResponse updateUsage(Long id, UpdateDailyUsageRequest request) {

        MachineDailyUsage usage = usageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usage not found"));

        AddMachine machine = usage.getMachine();

        double restoredFuel = machine.getCurrentFuel() + usage.getFuelUsed();
        double totalFuel = restoredFuel + request.getFuelAdded();

        double fuelUsed;
        String workDone;

        if (machine.getUsageType() == MachineUsageType.PER_KM) {
            fuelUsed = request.getKmRun() / machine.getKmPerLiter();
            usage.setKmRun(request.getKmRun());
            usage.setHoursWorked(null);
            workDone = request.getKmRun() + " KM";
        } else {
            fuelUsed = request.getHoursWorked() * machine.getLiterPerHour();
            usage.setHoursWorked(request.getHoursWorked());
            usage.setKmRun(null);
            workDone = request.getHoursWorked() + " HR";
        }

        if (fuelUsed > totalFuel) {
            throw new RuntimeException("Not enough fuel available");
        }

        double remainingFuel = totalFuel - fuelUsed;

        machine.setCurrentFuel(remainingFuel);
        machineRepository.save(machine);

        usage.setFuelAdded(request.getFuelAdded());
        usage.setFuelUsed(fuelUsed);
        usage.setRemainingFuel(remainingFuel);
        usageRepository.save(usage);

        DailyUsageResponse response = new DailyUsageResponse();
        response.setId(usage.getId());
        response.setDate(usage.getDate());
        response.setFuelAdded(usage.getFuelAdded());
        response.setWorkDone(workDone);
        response.setFuelUsed(fuelUsed);
        response.setRemainingFuel(remainingFuel);

        return response;
    }

    public void deleteUsage(Long id) {

        MachineDailyUsage usage = usageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usage not found"));

        AddMachine machine = usage.getMachine();
        machine.setCurrentFuel(machine.getCurrentFuel() + usage.getFuelUsed());
        machineRepository.save(machine);

        usageRepository.delete(usage);
    }

    public DailyUsageResponse updateDailyUsage(Long usageId, DailyUsageRequest request) {

        MachineDailyUsage usage = usageRepository.findById(usageId)
                .orElseThrow(() -> new RuntimeException("Usage not found"));

        AddMachine machine = usage.getMachine();

        double previousFuelAdded = usage.getFuelAdded() != null ? usage.getFuelAdded() : 0.0;
        double previousFuelUsed = usage.getFuelUsed() != null ? usage.getFuelUsed() : 0.0;

        double restoredFuel = machine.getCurrentFuel() + previousFuelUsed - previousFuelAdded;

        double totalFuel = restoredFuel + request.getFuelAdded();
        double fuelUsed;
        String workDone;

        if (machine.getUsageType() == MachineUsageType.PER_KM) {
            fuelUsed = request.getKmRun() / machine.getKmPerLiter();
            workDone = request.getKmRun() + " KM";
        } else {
            fuelUsed = request.getHoursWorked() * machine.getLiterPerHour();
            workDone = request.getHoursWorked() + " HR";
        }

        if (fuelUsed > totalFuel) {
            throw new RuntimeException("Not enough fuel available");
        }

        double remainingFuel = totalFuel - fuelUsed;

        machine.setCurrentFuel(remainingFuel);
        machineRepository.save(machine);

        usage.setFuelAdded(request.getFuelAdded());
        usage.setKmRun(request.getKmRun());
        usage.setHoursWorked(request.getHoursWorked());
        usage.setFuelUsed(fuelUsed);
        usage.setRemainingFuel(remainingFuel);
        usageRepository.save(usage);

        DailyUsageResponse response = new DailyUsageResponse();
        response.setId(usage.getId());
        response.setDate(usage.getDate());
        response.setFuelAdded(request.getFuelAdded());
        response.setWorkDone(workDone);
        response.setFuelUsed(fuelUsed);
        response.setRemainingFuel(remainingFuel);

        return response;
    }

    public List<DailyUsageResponse> getUsageByMachineId(Long machineId) {

        List<MachineDailyUsage> usages =
                usageRepository.findByMachine_IdOrderByDateDesc(machineId);

//        if (usages.isEmpty()) {
//            throw new RuntimeException("No usage found for this machine");
//        }

        return usages.stream().map(usage -> {

            DailyUsageResponse response = new DailyUsageResponse();
            response.setId(usage.getId());
            response.setDate(usage.getDate());
            response.setFuelAdded(usage.getFuelAdded());
            response.setFuelUsed(usage.getFuelUsed());
            response.setRemainingFuel(usage.getRemainingFuel());

            if (usage.getKmRun() != null) {
                response.setWorkDone(usage.getKmRun() + " KM");
            } else {
                response.setWorkDone(usage.getHoursWorked() + " HR");
            }

            return response;

        }).toList();
    }

}
