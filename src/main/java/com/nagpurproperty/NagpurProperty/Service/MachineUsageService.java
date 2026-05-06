package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.MachineDto.fuelDto.DailyUsageRequest;
import com.nagpurproperty.NagpurProperty.DTO.MachineDto.fuelDto.DailyUsageResponse;
import com.nagpurproperty.NagpurProperty.DTO.MachineDto.fuelDto.UpdateDailyUsageRequest;
import com.nagpurproperty.NagpurProperty.Entity.AddMachine;
import com.nagpurproperty.NagpurProperty.Entity.FuelLog;
import com.nagpurproperty.NagpurProperty.Entity.MachineDailyUsage;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.MachineUsageType;
import com.nagpurproperty.NagpurProperty.Repository.AddMachineRepository;
import com.nagpurproperty.NagpurProperty.Repository.MachineDailyUsageRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class MachineUsageService {

    @Autowired
    private AddMachineRepository machineRepository;

    @Autowired
    private MachineDailyUsageRepository usageRepository;

    @Autowired
    private FirebaseStorageService firebaseStorageService;


//    @Autowired
//    private FileService fileService;

//
//    public DailyUsageResponse createFuelLog(DailyUsageRequest req) {
//
//        if (req.getTodayWorkingHr() < req.getPreWorkingHr()) {
//            throw new RuntimeException("Invalid working hours");
//        }
//
//        double totalFuel = req.getPreviousFuel() + req.getFuelAdded();
//
//        double useReading = req.getCurrentReading() - req.getPreviousReading();
//
//        double difference = req.getTodayWorkingHr() - req.getPreWorkingHr();
//
//        Optional<MachineDailyUsage> lastLogOpt =
//                usageRepository.findTopByVehicleIdOrderByDateDesc(req.getVehicleId());
//
//        String status = "NORMAL";
//
//        if (lastLogOpt.isPresent()) {
//
//            MachineDailyUsage lastLog = lastLogOpt.get();
//
//            double lastDifference = lastLog.getDifference();
//            double lastUseReading = lastLog.getUseReading();
//
//            boolean sameDiff = Math.abs(lastDifference - difference) <= 1;
//            boolean sameReading = Math.abs(lastUseReading - useReading) <= 5;
//
//            if (!(sameDiff && sameReading)) {
//                status = "DIFFERENT";
//            }
//        }
//
//        MachineDailyUsage log = new MachineDailyUsage();
//
//        log.setVehicleId(req.getVehicleId());
//        log.setDate(req.getDate());
//
//        log.setPreviousFuel(req.getPreviousFuel());
//        log.setFuelAdded(req.getFuelAdded());
//        log.setTotalFuel(totalFuel);
//
//        log.setPreviousReading(req.getPreviousReading());
//        log.setCurrentReading(req.getCurrentReading());
//        log.setUseReading(useReading);
//
//        log.setPreWorkingHr(req.getPreWorkingHr());
//        log.setTodayWorkingHr(req.getTodayWorkingHr());
//
//        log.setDifference(difference);
//        log.setStatus(status);
//
//        // ✅ image fields
//        log.setCurrentReadingImg(req.getCurrentReadingImg());
//        log.setBillImg(req.getBillImg());
//        log.setDashBordImg(req.getDashBordImg());
//
//        MachineDailyUsage saved = usageRepository.save(log);
//
//        // ✅ response mapping
//        DailyUsageResponse res = new DailyUsageResponse();
//
//        res.setId(saved.getId());
//        res.setVehicleId(saved.getVehicleId());
//        res.setDate(saved.getDate());
//
//        res.setPreviousFuel(saved.getPreviousFuel());
//        res.setFuelAdded(saved.getFuelAdded());
//        res.setTotalfule(saved.getTotalFuel());
//
//        res.setPreviousReading(saved.getPreviousReading());
//        res.setCurrentReading(saved.getCurrentReading());
//        res.setUseReading(saved.getUseReading());
//        res.setPreWorkingHr(saved.getPreWorkingHr());
//        res.setTotalworkingHr(saved.getTodayWorkingHr());
//
//        res.setDifference(saved.getDifference());
//        res.setStatus(saved.getStatus());
//
//        res.setCurrentReadingImg(saved.getCurrentReadingImg());
//        res.setBillImg(saved.getBillImg());
//        res.setDashBordImg(saved.getDashBordImg());
//
//        return res;
//    }


    @Transactional
    public DailyUsageResponse createFuelLog(
            DailyUsageRequest req,
            MultipartFile currentReadingImg,
            MultipartFile billImg,
            MultipartFile dashBordImg
    ) throws IOException {

        if (req.getTodayWorkingHr() < req.getPreWorkingHr()) {
            throw new RuntimeException("Invalid working hours");
        }

        double totalFuel = req.getPreviousFuel() + req.getFuelAdded();
        double useReading = req.getCurrentReading() - req.getPreviousReading();
        double difference = req.getTodayWorkingHr() - req.getPreWorkingHr();

        Optional<MachineDailyUsage> lastLogOpt =
                usageRepository.findTopByVehicleIdOrderByDateDesc(req.getVehicleId());

        String status = "NORMAL";

        if (lastLogOpt.isPresent()) {

            MachineDailyUsage lastLog = lastLogOpt.get();

            double lastDifference = lastLog.getDifference();
            double lastUseReading = lastLog.getUseReading();

            boolean sameDiff = Math.abs(lastDifference - difference) <= 1;
            boolean sameReading = Math.abs(lastUseReading - useReading) <= 5;

            if (!(sameDiff && sameReading)) {
                status = "DIFFERENT";
            }
        }

        MachineDailyUsage log = new MachineDailyUsage();

        log.setVehicleId(req.getVehicleId());
        log.setDate(req.getDate());

        log.setPreviousFuel(req.getPreviousFuel());
        log.setFuelAdded(req.getFuelAdded());
        log.setTotalFuel(totalFuel);

        log.setPreviousReading(req.getPreviousReading());
        log.setCurrentReading(req.getCurrentReading());
        log.setUseReading(useReading);

        log.setPreWorkingHr(req.getPreWorkingHr());
        log.setTodayWorkingHr(req.getTodayWorkingHr());

        log.setDifference(difference);
        log.setStatus(status);

        // 🔥 IMAGE UPLOAD (Same as DailyMaterial)
        if (currentReadingImg != null && !currentReadingImg.isEmpty()) {
            log.setCurrentReadingImg(firebaseStorageService.uploadFile(currentReadingImg));
        }

        if (billImg != null && !billImg.isEmpty()) {
            log.setBillImg(firebaseStorageService.uploadFile(billImg));
        }

        if (dashBordImg != null && !dashBordImg.isEmpty()) {
            log.setDashBordImg(firebaseStorageService.uploadFile(dashBordImg));
        }

        MachineDailyUsage saved = usageRepository.save(log);

        DailyUsageResponse res = new DailyUsageResponse();

        res.setId(saved.getId());
        res.setVehicleId(saved.getVehicleId());
        res.setDate(saved.getDate());

        res.setPreviousFuel(saved.getPreviousFuel());
        res.setFuelAdded(saved.getFuelAdded());
        res.setTotalfule(saved.getTotalFuel());

        res.setPreviousReading(saved.getPreviousReading());
        res.setCurrentReading(saved.getCurrentReading());
        res.setUseReading(saved.getUseReading());

        res.setTotalworkingHr(saved.getTodayWorkingHr());

        res.setDifference(saved.getDifference());
        res.setStatus(saved.getStatus());

       // res.setCurrentReadingImg(saved.getCurrentReadingImg());
       // res.setBillImg(saved.getBillImg());
        res.setCurrentReadingImg(firebaseStorageService.attachSignedUrls(saved.getCurrentReadingImg()));
        res.setBillImg(firebaseStorageService.attachSignedUrls(saved.getBillImg()));
        //res.setDashBordImg(saved.getDashBordImg());
        res.setDashBordImg(firebaseStorageService.attachSignedUrls(saved.getDashBordImg()));


        return res;
    }

    // 🔹 COMMON MAPPER
    private DailyUsageResponse map(MachineDailyUsage log) {

        DailyUsageResponse res = new DailyUsageResponse();

        res.setId(log.getId());
        res.setVehicleId(log.getVehicleId());
        res.setDate(log.getDate());

        res.setPreviousFuel(log.getPreviousFuel());
        res.setFuelAdded(log.getFuelAdded());
        res.setTotalfule(log.getTotalFuel());

        res.setPreviousReading(log.getPreviousReading());
        res.setCurrentReading(log.getCurrentReading());
        res.setUseReading(log.getUseReading());
        res.setPreWorkingHr(log.getPreWorkingHr());
        res.setTotalworkingHr(log.getTodayWorkingHr());

        res.setDifference(log.getDifference());
        res.setStatus(log.getStatus());

       // res.setCurrentReadingImg(log.getCurrentReadingImg());
        res.setCurrentReadingImg(firebaseStorageService.attachSignedUrls(log.getCurrentReadingImg()));

        // res.setBillImg(log.getBillImg());
        res.setBillImg(firebaseStorageService.attachSignedUrls(log.getBillImg()));

       // res.setDashBordImg(log.getDashBordImg());
        res.setDashBordImg(firebaseStorageService.attachSignedUrls(log.getDashBordImg()));


        return res;
    }

    // 🔹 GET BY ID
    public DailyUsageResponse getById(Long id) {
        MachineDailyUsage log = usageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Data not found"));
        return map(log);
    }

    // 🔹 GET ALL
    public List<DailyUsageResponse> getAll() {
        return usageRepository.findAll()
                .stream()
                .map(this::map)
                .toList();
    }

    // 🔹 GET BY MACHINE ID
    public List<DailyUsageResponse> getByMachineId(Long vehicleId) {
        return usageRepository.findByVehicleId(vehicleId)
                .stream()
                .map(this::map)
                .toList();
    }

    // 🔹 DELETE
    public String delete(Long id) {
        MachineDailyUsage log = usageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Data not found"));

        usageRepository.delete(log);
        return "Deleted successfully";
    }

    // 🔹 UPDATE (EDIT)
    public DailyUsageResponse update(Long id, DailyUsageRequest req) {

        MachineDailyUsage log = usageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Data not found"));

        if (req.getTodayWorkingHr() < req.getPreWorkingHr()) {
            throw new RuntimeException("Invalid working hours");
        }

        double totalFuel = req.getPreviousFuel() + req.getFuelAdded();
        double useReading = req.getCurrentReading() - req.getPreviousReading();
        double difference = req.getTodayWorkingHr() - req.getPreWorkingHr();

        Optional<MachineDailyUsage> lastLogOpt =
                usageRepository.findTopByVehicleIdOrderByDateDesc(req.getVehicleId());

        String status = "NORMAL";

        if (lastLogOpt.isPresent()) {

            MachineDailyUsage lastLog = lastLogOpt.get();

            double lastDifference = lastLog.getDifference();
            double lastUseReading = lastLog.getUseReading();

            boolean sameDiff = Math.abs(lastDifference - difference) <= 1;
            boolean sameReading = Math.abs(lastUseReading - useReading) <= 5;

            if (!(sameDiff && sameReading)) {
                status = "DIFFERENT";
            }
        }

        // update values
        log.setVehicleId(req.getVehicleId());
        log.setDate(req.getDate());

        log.setPreviousFuel(req.getPreviousFuel());
        log.setFuelAdded(req.getFuelAdded());
        log.setTotalFuel(totalFuel);

        log.setPreviousReading(req.getPreviousReading());
        log.setCurrentReading(req.getCurrentReading());
        log.setUseReading(useReading);

        log.setPreWorkingHr(req.getPreWorkingHr());
        log.setTodayWorkingHr(req.getTodayWorkingHr());

        log.setDifference(difference);
        log.setStatus(status);

//        log.setCurrentReadingImg(req.getCurrentReadingImg());
//        log.setBillImg(req.getBillImg());
//        log.setDashBordImg(req.getDashBordImg());

        log.setCurrentReadingImg(firebaseStorageService.attachSignedUrls(req.getCurrentReadingImg()));
        log.setBillImg(firebaseStorageService.attachSignedUrls(req.getBillImg()));
        log.setDashBordImg(firebaseStorageService.attachSignedUrls(req.getDashBordImg()));

        return map(usageRepository.save(log));
    }







































//    public DailyUsageResponse addDailyUsage(DailyUsageRequest request) {
//
//        AddMachine machine = machineRepository.findById(request.getMachineId())
//                .orElseThrow(() -> new RuntimeException("Machine not found"));
//
//        double totalFuel = machine.getCurrentFuel() + request.getFuelAdded();
//        double fuelUsed;
//        String workDone;
//
//        if (machine.getUsageType() == MachineUsageType.PER_KM) {
//            fuelUsed = request.getKmRun() / machine.getKmPerLiter();
//            workDone = request.getKmRun() + " KM";
//        } else {
//            fuelUsed = request.getHoursWorked() * machine.getLiterPerHour();
//            workDone = request.getHoursWorked() + " HR";
//        }
//
//        if (fuelUsed > totalFuel) {
//            throw new RuntimeException("Not enough fuel available");
//        }
//
//        double remainingFuel = totalFuel - fuelUsed;
//
//        machine.setCurrentFuel(remainingFuel);
//        machineRepository.save(machine);
//
//        MachineDailyUsage usage = new MachineDailyUsage();
//        usage.setMachine(machine);
//        usage.setDate(LocalDate.now());
//        usage.setFuelAdded(request.getFuelAdded());
//        usage.setKmRun(request.getKmRun());
//        usage.setHoursWorked(request.getHoursWorked());
//        usage.setFuelUsed(fuelUsed);
//        usage.setRemainingFuel(remainingFuel);
//        usageRepository.save(usage);
//
//        DailyUsageResponse response = new DailyUsageResponse();
//        response.setId(usage.getId());
//        response.setDate(usage.getDate());
//        response.setFuelAdded(request.getFuelAdded());
//        response.setWorkDone(workDone);
//        response.setFuelUsed(fuelUsed);
//        response.setRemainingFuel(remainingFuel);
//
//        return response;
//    }
//    public List<DailyUsageResponse> getAllUsage() {
//
//        return usageRepository.findAll().stream().map(usage -> {
//
//            DailyUsageResponse response = new DailyUsageResponse();
//            response.setId(usage.getId());
//            response.setDate(usage.getDate());
//            response.setFuelAdded(usage.getFuelAdded());
//            response.setFuelUsed(usage.getFuelUsed());
//            response.setRemainingFuel(usage.getRemainingFuel());
//
//            response.setCurrentFuel(usage.getMachine().getCurrentFuel());
//
//            if (usage.getKmRun() != null) {
//                response.setWorkDone(usage.getKmRun() + " KM");
//            } else {
//                response.setWorkDone(usage.getHoursWorked() + " HR");
//            }
//
//            return response;
//        }).toList();
//    }
//
//    public DailyUsageResponse getUsageById(Long id) {
//
//        MachineDailyUsage usage = usageRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Usage not found"));
//
//        DailyUsageResponse response = new DailyUsageResponse();
//        response.setId(usage.getId());
//        response.setDate(usage.getDate());
//        response.setFuelAdded(usage.getFuelAdded());
//        response.setFuelUsed(usage.getFuelUsed());
//        response.setRemainingFuel(usage.getRemainingFuel());
//        response.setKmRun(usage.getKmRun());
//        response.setHoursWorked(usage.getHoursWorked());
////
////        if (usage.getKmRun() != null) {
////            response.setWorkDone(usage.getKmRun() + " KM");
////        } else {
////            response.setWorkDone(usage.getHoursWorked() + " HR");
////        }
//
//        return response;
//    }
//
//    public DailyUsageResponse updateUsage(Long id, UpdateDailyUsageRequest request) {
//
//        MachineDailyUsage usage = usageRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Usage not found"));
//
//        AddMachine machine = usage.getMachine();
//
//        double restoredFuel = machine.getCurrentFuel() + usage.getFuelUsed();
//        double totalFuel = restoredFuel + request.getFuelAdded();
//
//        double fuelUsed;
//        String workDone;
//
//        if (machine.getUsageType() == MachineUsageType.PER_KM) {
//            fuelUsed = request.getKmRun() / machine.getKmPerLiter();
//            usage.setKmRun(request.getKmRun());
//            usage.setHoursWorked(null);
//            workDone = request.getKmRun() + " KM";
//        } else {
//            fuelUsed = request.getHoursWorked() * machine.getLiterPerHour();
//            usage.setHoursWorked(request.getHoursWorked());
//            usage.setKmRun(null);
//            workDone = request.getHoursWorked() + " HR";
//        }
//
//        if (fuelUsed > totalFuel) {
//            throw new RuntimeException("Not enough fuel available");
//        }
//
//        double remainingFuel = totalFuel - fuelUsed;
//
//        machine.setCurrentFuel(remainingFuel);
//        machineRepository.save(machine);
//
//        usage.setFuelAdded(request.getFuelAdded());
//        usage.setFuelUsed(fuelUsed);
//        usage.setRemainingFuel(remainingFuel);
//        usageRepository.save(usage);
//
//        DailyUsageResponse response = new DailyUsageResponse();
//        response.setId(usage.getId());
//        response.setDate(usage.getDate());
//        response.setFuelAdded(usage.getFuelAdded());
//        response.setWorkDone(workDone);
//        response.setFuelUsed(fuelUsed);
//        response.setRemainingFuel(remainingFuel);
//
//        return response;
//    }
//
//    public void deleteUsage(Long id) {
//
//        MachineDailyUsage usage = usageRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Usage not found"));
//
//        AddMachine machine = usage.getMachine();
//        machine.setCurrentFuel(machine.getCurrentFuel() + usage.getFuelUsed());
//        machineRepository.save(machine);
//
//        usageRepository.delete(usage);
//    }
//
//    public DailyUsageResponse updateDailyUsage(Long usageId, DailyUsageRequest request) {
//
//        MachineDailyUsage usage = usageRepository.findById(usageId)
//                .orElseThrow(() -> new RuntimeException("Usage not found"));
//
//        AddMachine machine = usage.getMachine();
//
//        double previousFuelAdded = usage.getFuelAdded() != null ? usage.getFuelAdded() : 0.0;
//        double previousFuelUsed = usage.getFuelUsed() != null ? usage.getFuelUsed() : 0.0;
//
//        double restoredFuel = machine.getCurrentFuel() + previousFuelUsed - previousFuelAdded;
//
//        double totalFuel = restoredFuel + request.getFuelAdded();
//        double fuelUsed;
//        String workDone;
//
//        if (machine.getUsageType() == MachineUsageType.PER_KM) {
//            fuelUsed = request.getKmRun() / machine.getKmPerLiter();
//            workDone = request.getKmRun() + " KM";
//        } else {
//            fuelUsed = request.getHoursWorked() * machine.getLiterPerHour();
//            workDone = request.getHoursWorked() + " HR";
//        }
//
//        if (fuelUsed > totalFuel) {
//            throw new RuntimeException("Not enough fuel available");
//        }
//
//        double remainingFuel = totalFuel - fuelUsed;
//
//        machine.setCurrentFuel(remainingFuel);
//        machineRepository.save(machine);
//
//        usage.setFuelAdded(request.getFuelAdded());
//        usage.setKmRun(request.getKmRun());
//        usage.setHoursWorked(request.getHoursWorked());
//        usage.setFuelUsed(fuelUsed);
//        usage.setRemainingFuel(remainingFuel);
//        usageRepository.save(usage);
//
//        DailyUsageResponse response = new DailyUsageResponse();
//        response.setId(usage.getId());
//        response.setDate(usage.getDate());
//        response.setFuelAdded(request.getFuelAdded());
//        response.setWorkDone(workDone);
//        response.setFuelUsed(fuelUsed);
//        response.setRemainingFuel(remainingFuel);
//
//        return response;
//    }
//
//    public List<DailyUsageResponse> getUsageByMachineId(Long machineId) {
//
//        List<MachineDailyUsage> usages =
//                usageRepository.findByMachine_IdOrderByDateDesc(machineId);
//
////        if (usages.isEmpty()) {
////            throw new RuntimeException("No usage found for this machine");
////        }
//
//        return usages.stream().map(usage -> {
//
//            DailyUsageResponse response = new DailyUsageResponse();
//            response.setId(usage.getId());
//            response.setDate(usage.getDate());
//            response.setFuelAdded(usage.getFuelAdded());
//            response.setFuelUsed(usage.getFuelUsed());
//            response.setRemainingFuel(usage.getRemainingFuel());
//
//            if (usage.getKmRun() != null) {
//                response.setWorkDone(usage.getKmRun() + " KM");
//            } else {
//                response.setWorkDone(usage.getHoursWorked() + " HR");
//            }
//
//            return response;
//
//        }).toList();
//    }

}
