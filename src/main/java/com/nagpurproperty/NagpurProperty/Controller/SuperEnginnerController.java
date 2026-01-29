package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.Entity.SuperEnginner;
import com.nagpurproperty.NagpurProperty.Service.AdminService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class SuperEnginnerController {

    @Autowired
    private AdminService adminService;


    @PostConstruct
    public void initRoleAndUser() {
        adminService.initRoleAndUser();
    }
    @PostMapping({"/register-SuperEnginner"})
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public SuperEnginner registerSuperEnginner(@RequestBody SuperEnginner superEnginner) {
        return adminService.registerSuperEnginner(superEnginner);
    }


}
