package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.VendorDto.VendorDto;
import com.nagpurproperty.NagpurProperty.DTO.VendorDto.VendorResponse;
import com.nagpurproperty.NagpurProperty.Entity.Vendor;
import com.nagpurproperty.NagpurProperty.Service.VendorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@PreAuthorize("hasAnyRole('Admin','SuperAdmin','Engineer','SuperEngineer','Head')")
public class VendorController {
    @Autowired
    private VendorService vendorService;

    @PostMapping("/createVendor")
    public ResponseEntity<Vendor> createVendor(@RequestBody VendorDto vendorDto){
        Vendor saveVendor=vendorService.createVendor(vendorDto);
        return ResponseEntity.ok(saveVendor);

    }

    @GetMapping("/showAllvendor")
    public ResponseEntity<List<VendorResponse>> getAllVenoder(){
        List<VendorResponse> showAllvendor=vendorService.getAllVendor();
        return ResponseEntity.ok(showAllvendor);
    }

//    @GetMapping("/showVendorByProjectId/{id}")
//    public ResponseEntity<List<VendorResponse>> getAllVendorBtProjectId(@PathVariable("id") Long id) {
//        List<VendorResponse> vendorList=vendorService.getAllVendorBtProjectId(id);
//        return ResponseEntity.ok(vendorList);
//    }

    @PutMapping("/updateVendor/{id}")
    public ResponseEntity<Vendor> updateVendor(@PathVariable Long id, @RequestBody VendorDto vendorDto) {
        Vendor updatedVendor = vendorService. updateVendor(id, vendorDto);
        return ResponseEntity.ok(updatedVendor);
    }

    @GetMapping("/getVendorById/{id}")
    public ResponseEntity<Vendor> getVendorById(@PathVariable("id") Long id) {
        Vendor vendor = vendorService.getVendorById(id);
        return ResponseEntity.ok(vendor);
    }

    @DeleteMapping("/vendors/{vendorId}")
    @PreAuthorize("hasAnyRole('Admin', 'Engineer')")
    public ResponseEntity<String> deleteVendor(@PathVariable Long vendorId) {
        vendorService.deleteVendorById(vendorId);
        return ResponseEntity.ok("Vendor deleted successfully with ID: " + vendorId);
    }

}
