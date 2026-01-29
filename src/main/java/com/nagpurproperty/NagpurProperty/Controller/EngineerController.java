package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.EngineerDto;
import com.nagpurproperty.NagpurProperty.Entity.Accountant;
import com.nagpurproperty.NagpurProperty.Entity.Engineer;
import com.nagpurproperty.NagpurProperty.Repository.EngineerRepository;
import com.nagpurproperty.NagpurProperty.Security.JwtService;
import com.nagpurproperty.NagpurProperty.Service.AdminService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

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
@PostMapping("/registerEngineer")
@PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
public ResponseEntity<Engineer> registerEngineer(@RequestBody EngineerDto engineerDto) {
    Engineer registered = adminService.registerEngineer(engineerDto);
    return ResponseEntity.ok(registered);
}
    @GetMapping("/allEngineers")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<List<Engineer>> getAllEngineers() {
        List<Engineer> engineers = adminService.getAllEngineers();
        return ResponseEntity.ok(engineers);
    }
    @GetMapping("/engineer/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<Engineer> getEngineer(@PathVariable Long id) {
        Engineer engineer = engineerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Engineer not found"));
        return ResponseEntity.ok(engineer);
    }
    @PutMapping("/updateEngineer/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<Engineer> updateEngineer(@PathVariable Long id, @RequestBody EngineerDto dto) {
        Engineer updated = adminService.updateEngineer(id, dto);
        return ResponseEntity.ok(updated);
    }


    @DeleteMapping("/deleteEngineer/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<String> deleteEngineer(@PathVariable Long id) {
        Engineer engineer = engineerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Engineer not found"));

        engineerRepository.delete(engineer);
        return ResponseEntity.ok("Engineer deleted successfully");
    }


}
