package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.MachineDto.AddMachineDto;
import com.nagpurproperty.NagpurProperty.DTO.MachineDto.MachineDTO;
import com.nagpurproperty.NagpurProperty.DTO.MachineDto.fuelDto.DailyUsageRequest;
import com.nagpurproperty.NagpurProperty.DTO.MachineDto.fuelDto.DailyUsageResponse;
import com.nagpurproperty.NagpurProperty.DTO.MachineDto.fuelDto.UpdateDailyUsageRequest;
import com.nagpurproperty.NagpurProperty.Service.AddMachineService;
import com.nagpurproperty.NagpurProperty.Service.MachineUsageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/machines")
public class MachineController {


    @Autowired
    private AddMachineService service;
    @Autowired
    private MachineUsageService machineUsageService;

    @PostMapping
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
    public ResponseEntity<AddMachineDto> create(@RequestBody AddMachineDto dto) {
        return ResponseEntity.ok(service.create(dto));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
    public ResponseEntity<List<AddMachineDto>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
    public ResponseEntity<AddMachineDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
    public ResponseEntity<AddMachineDto> update(@PathVariable Long id, @RequestBody AddMachineDto dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/singleMechine")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
    public List<MachineDTO> getAllMachinesBasic() {
        return service.getAllMachines();
    }

//------------------------------------mechine fuel section---------





//    @PostMapping("/create")
//    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
//    public ResponseEntity<DailyUsageResponse> createFuel(@RequestBody DailyUsageRequest req) {
//        return ResponseEntity.ok(machineUsageService.createFuelLog(req));
//    }


    @PostMapping(value = "/create", consumes = {"multipart/form-data"})
    public ResponseEntity<DailyUsageResponse> createFuel(

            @RequestPart("data") DailyUsageRequest req,

            @RequestPart(value = "currentReadingImg", required = false) MultipartFile currentReadingImg,
            @RequestPart(value = "billImg", required = false) MultipartFile billImg,
            @RequestPart(value = "dashBordImg", required = false) MultipartFile dashBordImg

    ) throws IOException {

        return ResponseEntity.ok(
                machineUsageService.createFuelLog(
                        req,
                        currentReadingImg,
                        billImg,
                        dashBordImg
                )
        );
    }

    // GET BY ID
    @GetMapping("/fuel/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")

    public ResponseEntity<DailyUsageResponse> getByDailyUsageId(@PathVariable Long id) {
        return ResponseEntity.ok(machineUsageService.getById(id));
    }

    // GET ALL
    @GetMapping("/fuel/all")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
    public ResponseEntity<List<DailyUsageResponse>> getAllDailyUsage() {
        return ResponseEntity.ok(machineUsageService.getAll());
    }

    // GET BY MACHINE ID
    @GetMapping("/machine/{vehicleId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
    public ResponseEntity<List<DailyUsageResponse>> getByMachineId(@PathVariable Long vehicleId) {
        return ResponseEntity.ok(machineUsageService.getByMachineId(vehicleId));
    }

    // UPDATE
    @PutMapping("/update/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
    public ResponseEntity<DailyUsageResponse> update(
            @PathVariable Long id,
            @RequestBody DailyUsageRequest req) {
        return ResponseEntity.ok(machineUsageService.update(id, req));
    }

    // DELETE
    @DeleteMapping("/fuel/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
    public ResponseEntity<String> deletebyid(@PathVariable Long id) {
        return ResponseEntity.ok(machineUsageService.delete(id));
    }




//    @PostMapping("/machine-usage/daily")
//    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
//    public ResponseEntity<DailyUsageResponse> addUsage(
//            @RequestBody DailyUsageRequest request) {
//        return ResponseEntity.ok(machineUsageService.addDailyUsage(request));
//    }
//    @GetMapping("/machine-usage")
//    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
//    public ResponseEntity<List<DailyUsageResponse>> getAllUsage() {
//        return ResponseEntity.ok(machineUsageService.getAllUsage());
//    }
//    @GetMapping("/machine-usage/{id}")
//    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
//    public ResponseEntity<DailyUsageResponse> getUsageById(@PathVariable Long id) {
//        return ResponseEntity.ok(machineUsageService.getUsageById(id));
//    }
//
//
//    @GetMapping("/machine-usage/by-machine/{machineId}")
//    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
//    public ResponseEntity<List<DailyUsageResponse>> getUsageByMachineId(
//            @PathVariable Long machineId) {
//
//        return ResponseEntity.ok(machineUsageService.getUsageByMachineId(machineId));
//    }
//
//    @PutMapping("/machine-usage/{id}")
//    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer')")
//    public ResponseEntity<DailyUsageResponse> updateUsage(
//            @PathVariable Long id,
//            @RequestBody UpdateDailyUsageRequest request) {
//        return ResponseEntity.ok(machineUsageService.updateUsage(id, request));
//    }
//
//    @DeleteMapping("/machine-usage/{id}")
//    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
//    public ResponseEntity<String> deleteUsage(@PathVariable Long id) {
//        machineUsageService.deleteUsage(id);
//        return ResponseEntity.ok("Daily usage deleted successfully");
//    }
//    @PutMapping("/machine-usage/daily/{usageId}")
//    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
//    public ResponseEntity<DailyUsageResponse> updateUsage(
//            @PathVariable Long usageId,
//            @RequestBody DailyUsageRequest request) {
//
//        return ResponseEntity.ok(machineUsageService.updateDailyUsage(usageId, request));
//    }



}
