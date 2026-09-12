package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.MachineDto.DriverDto.DriverResponse;
import com.nagpurproperty.NagpurProperty.Entity.Admin;
import com.nagpurproperty.NagpurProperty.Entity.Driver;
import com.nagpurproperty.NagpurProperty.Repository.DriverRepository;
import com.nagpurproperty.NagpurProperty.Security.JwtService;
import com.nagpurproperty.NagpurProperty.Service.AdminService;
import com.nagpurproperty.NagpurProperty.Service.DriverService;
import com.nagpurproperty.NagpurProperty.Service.ProjectService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
//@PreAuthorize("hasRole('Admin')")
public class DriverController {

    @Autowired
    private AdminService adminService;
    @Autowired
    private JwtService jwtService;

    @Autowired
    private DriverService driverService;

    @Autowired
    private DriverRepository driverRepository;


    @PostConstruct
    public void initRoleAndUser() {
        adminService.initRoleAndUser();
    }

    @PostMapping({"/Driver/registerDriver"})
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public Driver registerNewDriver(@RequestBody Driver driver) {
        return adminService.registerDriver(driver);
    }


//    @GetMapping("/show-All")
//    public List<Driver> getAllDriver(){
//        return driverService.AllDriver();
//
//    }
@GetMapping("/show-All")
@PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
public List<DriverResponse> getDrivers() {
    return driverRepository.findAll().stream()
            .map(driver -> new DriverResponse(
                    driver.getId(),
                    driver.getName(),
                    driver.getEmail(),
                    driver.getDriverStatus().name()
            ))
            .toList();
}

    @PutMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public Driver updateDriverStatus(@PathVariable Long id, @RequestParam String status) {
        return driverService.updateDriverStatus(id, status);
    }


}
