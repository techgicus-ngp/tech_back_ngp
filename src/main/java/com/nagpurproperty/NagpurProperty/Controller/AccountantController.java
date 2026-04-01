package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.Entity.Accountant;
import com.nagpurproperty.NagpurProperty.Entity.Admin;
import com.nagpurproperty.NagpurProperty.Security.JwtService;
import com.nagpurproperty.NagpurProperty.Service.AdminService;
import jakarta.annotation.PostConstruct;
import jakarta.persistence.Entity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AccountantController {
    @Autowired
    private AdminService adminService;
    @Autowired
    private JwtService jwtService;
    @PostConstruct
    public void initRoleAndUser() {
        adminService.initRoleAndUser();
    }


    @PostMapping({"/registerAccountant"})
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public Accountant registerAccountant(@RequestBody Accountant accountant) {
        return adminService.registerAccountant(accountant);
    }

}
