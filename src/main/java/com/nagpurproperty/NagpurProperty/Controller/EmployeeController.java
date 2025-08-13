package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.Entity.Accountant;
import com.nagpurproperty.NagpurProperty.Entity.Employee;
import com.nagpurproperty.NagpurProperty.Security.JwtService;
import com.nagpurproperty.NagpurProperty.Service.AdminService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class EmployeeController {
    @Autowired
    private AdminService adminService;
    @Autowired
    private JwtService jwtService;
    @PostConstruct
    public void initRoleAndUser() {
        adminService.initRoleAndUser();
    }
//    @PostMapping({"/registerEmployee"})
//    public Employee registerAccountant(@RequestBody Employee employee) {
//        return adminService.registerEmployee(employee);
//    }
}
