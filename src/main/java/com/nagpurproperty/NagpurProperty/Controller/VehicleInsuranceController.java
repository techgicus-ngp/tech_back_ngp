package com.nagpurproperty.NagpurProperty.Controller;


import com.nagpurproperty.NagpurProperty.Entity.VehicleInsurance;
import com.nagpurproperty.NagpurProperty.Service.FileService;
import com.nagpurproperty.NagpurProperty.Service.VehicleInsuranceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/insurance")
public class VehicleInsuranceController {

    @Autowired
    private VehicleInsuranceService vehicleInsuranceService;
    @Autowired
    private FileService fileService;


    @PostMapping("/create")
    @PreAuthorize("hasAnyRole('Admin','SuperEngineer', 'Engineer')")
    public ResponseEntity<VehicleInsurance> createInsurance(
            @RequestPart("data") VehicleInsurance insurance,
            @RequestPart(value = "image", required = false) MultipartFile imageFile) throws IOException {

        if (imageFile != null && !imageFile.isEmpty()) {
            String uploadedUrl = fileService.uploadFile(imageFile);
            insurance.setImages(uploadedUrl);
        }

        return ResponseEntity.ok(vehicleInsuranceService.create(insurance));
    }



    // GET ALL
    @GetMapping("/all")
    public ResponseEntity<List<VehicleInsurance>> getAllInsurance() {
        return ResponseEntity.ok(vehicleInsuranceService.getAll());
    }


    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<VehicleInsurance> getInsuranceById(@PathVariable Long id) {
        return ResponseEntity.ok(vehicleInsuranceService.getById(id));
    }


    // UPDATE
    @PutMapping("/update/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperEngineer','Engineer')")
    public ResponseEntity<VehicleInsurance> updateInsurance(
            @PathVariable Long id,
            @RequestPart("data") VehicleInsurance updatedData,
            @RequestPart(value = "image", required = false) MultipartFile imageFile) throws IOException {

        if (imageFile != null && !imageFile.isEmpty()) {
            String uploadedUrl = fileService.uploadFile(imageFile);
            updatedData.setImages(uploadedUrl);
        }

        return ResponseEntity.ok(vehicleInsuranceService.update(id, updatedData));
    }


    // DELETE
    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperEngineer')")
    public ResponseEntity<String> deleteInsurance(@PathVariable Long id) {
        vehicleInsuranceService.delete(id);
        return ResponseEntity.ok("Insurance deleted successfully");
    }
}
