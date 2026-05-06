package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.MachineDto.AverageHistoryDTO;
import com.nagpurproperty.NagpurProperty.DTO.MachineDto.FuelLogResponseDto;
import com.nagpurproperty.NagpurProperty.Entity.FuelLog;
import com.nagpurproperty.NagpurProperty.Service.FileService;
import com.nagpurproperty.NagpurProperty.Service.FirebaseStorageService;
import com.nagpurproperty.NagpurProperty.Service.FuelLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
public class FuelLogController {
    
    private final FuelLogService fuelLogService;


    private FirebaseStorageService firebaseStorageService;
    

   // private FileService fileService;

    @Autowired 
    public FuelLogController(FuelLogService fuelLogService, FirebaseStorageService firebaseStorageService) {
        this.fuelLogService = fuelLogService;
        this.firebaseStorageService = firebaseStorageService;
    }


    // 🚗 Add Fuel Log (POST)
//        @PostMapping("/add")
//        public FuelLog addFuelLog(@RequestBody FuelLog fuelLog) {
//            return fuelLogService.addFuelLog(fuelLog);
//        }

    @PostMapping(value = "/add", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public FuelLog addFuelLog(
            @RequestPart("fuelLog") FuelLog fuelLog,
            @RequestPart(value = "odometerReadingImage", required = false) MultipartFile odometerImage,
            @RequestPart(value = "petrolPumpImage", required = false) MultipartFile petrolImage
    ) throws IOException {

        if (odometerImage != null && !odometerImage.isEmpty()) {
            String odometerUrl = firebaseStorageService.uploadFile(odometerImage);
            fuelLog.setOdometerReadingImage(odometerUrl);
        }
        if (petrolImage != null && !petrolImage.isEmpty()) {
            String petrolUrl = firebaseStorageService.uploadFile(petrolImage);
            fuelLog.setPetrolPumpImage(petrolUrl);
        }

        return fuelLogService.addFuelLog(fuelLog);
    }


    // 📜 Get All Logs for a Vehicle
    @GetMapping("/logs/{vehicleId}")
    @PreAuthorize("hasRole('Admin')")
    public List<FuelLogResponseDto> getLogs(@PathVariable Long vehicleId) {
        return fuelLogService.getLogsByVehicle(vehicleId);
    }
    // 📊 Get Average Fuel Consumption (Mileage)
    @GetMapping("/average/{vehicleId}")
    @PreAuthorize("hasRole('Admin')")
    public Double getAverage(@PathVariable Long vehicleId) {
        return fuelLogService.calculateAverage(vehicleId);
    }


    @GetMapping("/average/history/{vehicleId}")
    @PreAuthorize("hasRole('Admin')")
    public List<AverageHistoryDTO> getAverageHistory(@PathVariable Long vehicleId) {
        return fuelLogService.getAverageHistory(vehicleId);
    }
}
