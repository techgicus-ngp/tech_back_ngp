package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.CompanyDto.CompanyRequest;
import com.nagpurproperty.NagpurProperty.DTO.CompanyDto.CompanyResponse;
import com.nagpurproperty.NagpurProperty.Service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CompanyController {

      private CompanyService companyService;

    @Autowired
    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }


    @PostMapping("/created-company")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<CompanyResponse> createdCompany(@RequestBody CompanyRequest companyRequest){
        return ResponseEntity.ok(companyService.createdCompany(companyRequest));
    }


    @GetMapping("/get/companies")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<List<CompanyResponse>> getAllCompany(){
        return ResponseEntity.ok(companyService.getAllCompany());
    }


    @GetMapping("/company/{companyId}")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<CompanyResponse> getCompanyById(@PathVariable Long companyId){
        return ResponseEntity.ok(companyService.getCompanyById(companyId));
    }


    @PutMapping("/company/{companyId}")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<CompanyResponse> updateCompanyById(@PathVariable Long companyId,
                                                             @RequestBody CompanyRequest companyRequest){
        return ResponseEntity.ok(companyService.updateCompanyById(companyId,companyRequest));
    }


    @DeleteMapping("/company/{companyId}")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<String> deleteCompanyById(@PathVariable Long companyId){
        return ResponseEntity.ok(companyService.deleteCompanyById(companyId));
    }


}