package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.request.EngineerDto;
import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.response.EngineerResponse;
import com.nagpurproperty.NagpurProperty.Entity.Engineer;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeStatus;
import com.nagpurproperty.NagpurProperty.Repository.EngineerRepository;
import com.nagpurproperty.NagpurProperty.Security.JwtService;
import com.nagpurproperty.NagpurProperty.Service.AdminService;
import jakarta.annotation.PostConstruct;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")

public class EngineerController {

    @Autowired
    private AdminService adminService;
    @Autowired
    private JwtService jwtService;
    @Autowired
    private EngineerRepository engineerRepository;
    @PostConstruct
    public void initRoleAndUser() {
        adminService.initRoleAndUser();
    }
//    @PostMapping("/registerEngineerr")
//    @PreAuthorize("hasRole('Admin')")
//    public Engineer registeEngineerr(@RequestBody Engineer engineer) {
//        return adminService.registeEngineerr(engineer);
//    }


@PostMapping(value = "/registerEngineer", consumes = {"multipart/form-data", "application/json"})
@PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer')")
public ResponseEntity<EngineerResponse> registerEngineer(@Valid @RequestPart(value = "engineerDto",required = true) EngineerDto engineerDto,
                                                         @RequestPart(value = "aadharCardImg",required = false)MultipartFile aadharCardImg,
                                                         @RequestPart(value = "resume",required = false)MultipartFile resume) throws IOException {
    EngineerResponse registered = adminService.registerEngineer(engineerDto,aadharCardImg,resume);
    return ResponseEntity.ok(registered);
}


    @GetMapping("/allEngineers")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer')")
    public ResponseEntity<List<EngineerResponse>> getAllEngineers() {
        List<EngineerResponse> engineers = adminService.getAllEngineers();
        return ResponseEntity.ok(engineers);
    }

    @GetMapping("/engineer/working")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer')")
    public ResponseEntity<List<EngineerResponse>> getAllWorkingEngineers() {
        return ResponseEntity.ok(adminService.getAllWorkingEngineers());
    }

    @GetMapping("/engineer/{engineerId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer')")
    public ResponseEntity<EngineerResponse> getEngineerById(@PathVariable Long engineerId) {
        return ResponseEntity.ok(adminService.getEngineerById(engineerId));
    }


    @PutMapping("/engineer/update/{engineerId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer')")
    public ResponseEntity<EngineerResponse> updateEngineer(
            @PathVariable Long engineerId,
            @RequestPart EngineerDto request,
            @RequestPart EmployeeStatus engineerStatus,
            @RequestPart(value = "aadharCardImg",required = false)MultipartFile aadharCardImg,
            @RequestPart(value = "resume",required = false)MultipartFile resume) throws IOException {
        return ResponseEntity.ok(adminService.updateEngineer(engineerId, request, engineerStatus,aadharCardImg,resume));
    }

    @PatchMapping("/engineer/update/{engineerId}/status")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer')")
    public ResponseEntity<EngineerResponse> updateEngineerStatus(
            @PathVariable Long engineerId,
            @RequestParam EmployeeStatus engineerStatus) {
        return ResponseEntity.ok(adminService.updateEngineerStatus(engineerId, engineerStatus));
    }

    @GetMapping("/engineer/filter")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer')")
    public ResponseEntity<List<EngineerResponse>> getEngineersByStatus(
            @RequestParam EmployeeStatus engineerStatus) {
        return ResponseEntity.ok(adminService.getEngineersByStatus(engineerStatus));
    }


    @DeleteMapping("/deleteEngineer/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer')")
    public ResponseEntity<String> deleteEngineer(@PathVariable Long id) {
        Engineer engineer = engineerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Engineer not found"));
        engineerRepository.delete(engineer);
        return ResponseEntity.ok("Engineer deleted successfully");
    }


}
