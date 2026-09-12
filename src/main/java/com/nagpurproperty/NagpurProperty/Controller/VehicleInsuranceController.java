package com.nagpurproperty.NagpurProperty.Controller;


import com.nagpurproperty.NagpurProperty.DTO.MachineDto.VehicleInsuranceResponse;
import com.nagpurproperty.NagpurProperty.Entity.VehicleInsurance;
import com.nagpurproperty.NagpurProperty.Service.FileService;
import com.nagpurproperty.NagpurProperty.Service.FirebaseStorageService;
import com.nagpurproperty.NagpurProperty.Service.VehicleInsuranceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/insurance")
public class VehicleInsuranceController {

    @Autowired
    private VehicleInsuranceService vehicleInsuranceService;

//    @Autowired
//    private FirebaseStorageService firebaseStorageService;

      
//      @Autowired
//      private FileService fileService;


//    @PostMapping("/create")
//    @PreAuthorize("hasAnyRole('Admin','SuperEngineer', 'Engineer')")
//    public ResponseEntity<VehicleInsurance> createInsurance(
//            @RequestPart("data") VehicleInsurance insurance,
//            @RequestPart(value = "image", required = false) MultipartFile imageFile) throws IOException {
//
//        if (imageFile != null && !imageFile.isEmpty()) {
//            String uploadedUrl = fileService.uploadFile(imageFile);
//            insurance.setImages(uploadedUrl);
//        }
//
//        return ResponseEntity.ok(vehicleInsuranceService.create(insurance));
//    }

    @PostMapping("/create")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
    public ResponseEntity<VehicleInsurance> createInsurance(
            @RequestParam String mechineName,
            @RequestParam String insuranceCompanyName,
            @RequestParam Double amount,
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate,
            @RequestParam String insuranceType,
            @RequestParam String forwhom,
            @RequestParam Long machineId,
            @RequestParam(required = false) MultipartFile insuranceImage,
            @RequestParam(required = false) MultipartFile rcImage,
            @RequestParam(required = false) MultipartFile driverLicenseImage,
            @RequestParam String IDBvalue
    ) throws IOException {

        return ResponseEntity.ok(
                vehicleInsuranceService.create(
                        mechineName,
                        insuranceCompanyName,
                        amount,
                        startDate,
                        endDate,
                        insuranceType,
                        forwhom,
                        machineId,
                        insuranceImage,
                        rcImage,
                        driverLicenseImage,
                        IDBvalue
                )
        );
    }



    // GET ALL
    @GetMapping("/all")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
    public ResponseEntity<List<VehicleInsurance>> getAllInsurance() {
        return ResponseEntity.ok(vehicleInsuranceService.getAll());
    }


    // GET BY ID
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
    public ResponseEntity<VehicleInsuranceResponse> getInsuranceById(@PathVariable Long id) {
        return ResponseEntity.ok(vehicleInsuranceService.getInsuranceResponseById(id));
    }

    @GetMapping("/by-machine/{machineId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
    public ResponseEntity<List<VehicleInsuranceResponse>> getInsuranceByMachineId(
            @PathVariable Long machineId) {

        return ResponseEntity.ok(
                vehicleInsuranceService.getByMachineId(machineId)
        );
    }


    @PutMapping("/update/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
    public ResponseEntity<VehicleInsuranceResponse> updateInsurance(
            @PathVariable Long id,
            @RequestParam String insuranceCompanyName,
            @RequestParam Double amount,
            @RequestParam String startDate,
            @RequestParam String endDate,
            @RequestParam String insuranceType,
            @RequestParam String forwhom,
            @RequestParam(required = false) MultipartFile image,
            @RequestParam(required = false) MultipartFile rcimage,
            @RequestParam(required = false) MultipartFile driverlicenceimage,
            @RequestParam String IDBvalue

    ) throws IOException {

        return ResponseEntity.ok(
                vehicleInsuranceService.updateUsingRequestParam(
                        id,
                        insuranceCompanyName,
                        amount,
                        LocalDate.parse(startDate),
                        LocalDate.parse(endDate),
                        insuranceType,
                        forwhom,
                        image,
                        rcimage,
                        driverlicenceimage,
                      IDBvalue

                )
        );
    }


    // DELETE
    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer')")
    public ResponseEntity<String> deleteInsurance(@PathVariable Long id) {
        vehicleInsuranceService.delete(id);
        return ResponseEntity.ok("Insurance deleted successfully");
    }
}
