package com.nagpurproperty.NagpurProperty.Controller;
import com.nagpurproperty.NagpurProperty.DTO.ContractorDto.*;
import com.nagpurproperty.NagpurProperty.Entity.Contractor;
import com.nagpurproperty.NagpurProperty.Entity.ContractorInstallment;
import com.nagpurproperty.NagpurProperty.Service.ContractorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/api")
public class ContractorController {

    @Autowired
    private ContractorService contractorService;


private static final Logger logger = LoggerFactory.getLogger(ContractorController.class);



@PostMapping("/contractor/{projectId}")
@PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
public ResponseEntity<ContractorResponseDto> createContractor(
        @PathVariable Long projectId,
        @RequestBody ContractorRequestDto contractorDto) {
    ContractorResponseDto newContractor = contractorService.createContractor(projectId, contractorDto);
    return new ResponseEntity<>(newContractor, HttpStatus.CREATED);
}


    @GetMapping("/contractor")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<List<Contractor>> getAllContractors() {
        List<Contractor> contractors = contractorService.getAllContractors();
        return ResponseEntity.ok(contractors);
    }


    @PostMapping("/{id}/contractorInstallment")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<ContractorResponseDto> addContractorInstallment(
            @PathVariable Long id,
            @RequestBody List<ContractorInstallmentDto> contractorInstallments) {
        ContractorResponseDto result = contractorService.addContractorInstallment(id, contractorInstallments);
        return ResponseEntity.ok(result);
    }



    @PutMapping("/contractorInstallments/{installmentId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<ContractorResponseDto> updateContractorInstallment(
            @PathVariable Long installmentId,
            @RequestBody ContractorInstallmentDto updatedDto
    ) {
        ContractorResponseDto result = contractorService.updateContractorInstallmentById(installmentId, updatedDto);
        return ResponseEntity.ok(result);
    }



    @GetMapping("/getSingleInstallmentById/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<ContractorInstallment> getContractorInstallmentById(@PathVariable Long id){
        ContractorInstallment contractorInstallment=contractorService.getContractorInstallmentById(id);
        return   ResponseEntity.ok(contractorInstallment);
    }

    @DeleteMapping("/deleteContractorInstallment/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<Map<String, String>> deleteContractorInstallment(@PathVariable Long id) {
        contractorService.deleteContractorInstallment(id);
        return ResponseEntity.ok(Collections.singletonMap("message", "Deleted successfully"));
    }


//    @GetMapping("/{projectId}/contractors")
//    @PreAuthorize("hasAnyRole('Admin','AppUser')")
//    public ResponseEntity<List<ContractorResponseDto>> getContractorsByProject(@PathVariable Long projectId) {
//        List<ContractorResponseDto> contractors = contractorService.getContractorsByProject(projectId);
//        return ResponseEntity.ok(contractors);
//    }


    @GetMapping("/{projectId}/Contractor")
    @PreAuthorize("hasAnyRole('Admin','AppUser','SuperAdmin')")
    public ResponseEntity<List<AllContractorResponseDto>> getContractorByProject(@PathVariable Long projectId) {
        List<AllContractorResponseDto> contractors = contractorService.getContractorByProject(projectId);
        return ResponseEntity.ok(contractors);
    }

    @GetMapping("/Contractor/{id}")
    @PreAuthorize("hasAnyRole('Admin','AppUser','SuperAdmin')")
    public ResponseEntity<ContractorResponseDto> getContractorById(@PathVariable Long id) {
        ContractorResponseDto contractorDto = contractorService.getContractorById(id);
        return ResponseEntity.ok(contractorDto);
    }

@DeleteMapping("/deleteContractor/{id}")
@PreAuthorize("hasAnyRole('Admin','AppUser','SuperAdmin)")
public ResponseEntity<String> deleteContractor(@PathVariable Long id) {
    contractorService.deleteContractor(id);
    return ResponseEntity.ok("Contractor deleted successfully");
}

}
