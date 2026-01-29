package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.JwtRequest;
import com.nagpurproperty.NagpurProperty.DTO.JwtResponse;
import com.nagpurproperty.NagpurProperty.Entity.Admin;
import com.nagpurproperty.NagpurProperty.Entity.Project;
import com.nagpurproperty.NagpurProperty.Entity.SuperAdmin;
import com.nagpurproperty.NagpurProperty.Security.JwtService;
import com.nagpurproperty.NagpurProperty.Service.AdminService;
import com.nagpurproperty.NagpurProperty.Service.ProjectService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AdminController {

    @Autowired
    private AdminService adminService;
    @Autowired
    private JwtService jwtService;

    @Autowired
    private ProjectService projectService;
    @PostConstruct
    public void initRoleAndUser() {
        adminService.initRoleAndUser();
    }
    @PostMapping({"/registerAdmin"})
    public Admin registerNewAdmin(@RequestBody Admin admin) {
        return adminService.registerAdmin(admin);
    }

    @PostMapping({"/registerSuperAdmin"})
    public SuperAdmin registerSuperAdmin(@RequestBody SuperAdmin superAdmin){
        return adminService.registerSuperAdmin(superAdmin);

    }

    @PostMapping("/auth/login")
    public JwtResponse createJwtToken(@RequestBody JwtRequest jwtRequest) throws Exception {
        return jwtService.createJwtToken(jwtRequest);
    }
    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(@RequestParam String email) {
        adminService.generateResetToken(email);
        return ResponseEntity.ok("Password reset link sent to your email.");
    }
    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@RequestParam String token, @RequestParam String newPassword) {
        adminService.resetPassword(token, newPassword);
        return ResponseEntity.ok("Password reset successful.");
    }

    @PutMapping("/allowedSiteEngineer/{engineerId}/{projectId}")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<Project> allowedSiteEngineer(@PathVariable("engineerId") Long engineerId, @PathVariable("projectId") Long projectId) {
        Project allowedProject = projectService.allowedSiteSupervisor(engineerId, projectId);
        return ResponseEntity.ok(allowedProject);
    }
    @PutMapping("/releaseSiteEngineerr/{engineerId}/{projectId}")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<Project> releaseSiteEngineerr(@PathVariable("engineerId") Long engineerId, @PathVariable("projectId") Long projectId) {
        Project updatedProject = projectService.releaseSiteSupervisor(engineerId, projectId);
        return ResponseEntity.ok(updatedProject);
    }
}
