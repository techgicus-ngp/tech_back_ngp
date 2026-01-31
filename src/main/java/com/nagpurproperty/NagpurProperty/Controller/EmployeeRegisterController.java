//package com.nagpurproperty.NagpurProperty.Controller;
//
//import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.request.EmployeeRegisterRequest;
//import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.EmployeeRegisterResponse;
//import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeStatus;
//import com.nagpurproperty.NagpurProperty.Service.EmployeeRegisterService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api")
//@PreAuthorize("hasRole('Admin')")
//public class EmployeeRegisterController {
//
//    private EmployeeRegisterService employeeService;
//
//    @Autowired
//    public EmployeeRegisterController(EmployeeRegisterService employeeService) {
//        this.employeeService = employeeService;
//    }
//
//    @PostMapping("/register-employee")
//    public EmployeeRegisterResponse registerEmployee(@RequestParam Long departmentId, @RequestBody EmployeeRegisterRequest employeeRequest){
//        return employeeService.registerEmployee(departmentId,employeeRequest);
//    }
//
//    @GetMapping("/get/all-employee")
//    public ResponseEntity<List<EmployeeRegisterResponse>> getAllEmployee(){
//      return ResponseEntity.ok(employeeService.getAllEmployee());
//    }
//
//
//    @GetMapping("/department/{departmentId}/employee-list")
//    public ResponseEntity<List<EmployeeRegisterResponse>> getAllEmployeeByDepartmentId(@PathVariable Long departmentId){
//        return ResponseEntity.ok(employeeService.getAllEmployeeByDepartmentId(departmentId));
//    }
//
//    @GetMapping("/get/employee/{empId}")
//    public ResponseEntity<EmployeeRegisterResponse> getEmployeeByEmpId(@PathVariable Long empId){
//       return ResponseEntity.ok(employeeService.getEmployeeByEmpId(empId));
//    }
//
//
//    @PutMapping("/update/employee/{empId}")
//    public EmployeeRegisterResponse updateEmployee(@PathVariable Long empId,@RequestBody EmployeeRegisterRequest employeeRequest,@RequestParam EmployeeStatus employeeStatus){
//        return employeeService.updateEmployee(empId,employeeRequest,employeeStatus);
//    }
//
//
//    @PatchMapping("/update/employee/{empId}")
//    public EmployeeRegisterResponse updateEmployeeStatus(@PathVariable Long empId,@RequestParam EmployeeStatus employeeStatus){
//        return employeeService.updateEmployeeStatus(empId,employeeStatus);
//    }
//
//    @GetMapping("/department/{departmentId}/employee-list/according")
//    public ResponseEntity<List<EmployeeRegisterResponse>> getEmployeeListByEmployeeStatusAndDepartmentId(@PathVariable Long departmentId,@RequestParam EmployeeStatus employeeStatus){
//        return ResponseEntity.ok(employeeService.getEmployeeListByEmployeeStatusAndDepartmentId(departmentId,employeeStatus));
//    }
//}


package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.request.EmployeeRegisterRequest;
import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.EmployeeAndHeadResponse;
import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.EmployeeRegisterResponse;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeStatus;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeZone;
import com.nagpurproperty.NagpurProperty.Security.MyUserDetails;
import com.nagpurproperty.NagpurProperty.Service.EmployeeRegisterService;
import org.apache.tomcat.util.http.parser.Authorization;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.List;

@RestController
@RequestMapping("/api")
public class EmployeeRegisterController {

    private EmployeeRegisterService employeeService;

    @Autowired
    public EmployeeRegisterController(EmployeeRegisterService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/register-employee")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head')")
    public EmployeeRegisterResponse registerEmployee(@RequestParam Long departmentId, @RequestBody EmployeeRegisterRequest employeeRequest){
        return employeeService.registerEmployee(departmentId,employeeRequest);
    }

    @GetMapping("/get/all-employee")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head')")
    public ResponseEntity<List<EmployeeRegisterResponse>> getAllEmployee(Authentication authentication){
        MyUserDetails myUserDetails = (MyUserDetails) authentication.getPrincipal();
        Long currentUserId = myUserDetails.getId();

        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
        List<String> roles = authorities.stream()
                .map(GrantedAuthority::getAuthority)
                .map(role-> role.replace("ROLE_",""))
                .toList();

        String currentUserRole = roles.isEmpty() ? null : roles.get(0).trim().toUpperCase();

        return ResponseEntity.ok(employeeService.getAllEmployee(currentUserId,currentUserRole));
    }


    @GetMapping("/department/{departmentId}/employee-list")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head')")
    public ResponseEntity<List<EmployeeRegisterResponse>> getAllEmployeesByDepartmentId(@PathVariable Long departmentId){
        return ResponseEntity.ok(employeeService.getAllEmployeeByDepartmentId(departmentId));
    }

    @GetMapping("/get/employee/{empId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head')")
    public ResponseEntity<EmployeeRegisterResponse> getEmployeeByEmpId(@PathVariable Long empId){
        return ResponseEntity.ok(employeeService.getEmployeeByEmpId(empId));
    }


    @PutMapping("/update/employee/{empId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head')")
    public EmployeeRegisterResponse updateEmployee(@PathVariable Long empId,@RequestBody EmployeeRegisterRequest employeeRequest,@RequestParam EmployeeStatus employeeStatus){
        return employeeService.updateEmployee(empId,employeeRequest,employeeStatus);
    }


    @PatchMapping("/update/employee/{empId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head')")
    public EmployeeRegisterResponse updateEmployeeStatus(@PathVariable Long empId,@RequestParam EmployeeStatus employeeStatus){
        return employeeService.updateEmployeeStatus(empId,employeeStatus);
    }

    @GetMapping("/department/{departmentId}/employee-list/according")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head')")
    public ResponseEntity<List<EmployeeRegisterResponse>> getEmployeeListByEmployeeStatusAndDepartmentId(@PathVariable Long departmentId,@RequestParam EmployeeStatus employeeStatus){
        return ResponseEntity.ok(employeeService.getEmployeeListByEmployeeStatusAndDepartmentId(departmentId,employeeStatus));
    }



    //If the user is admin we show both head and employee in the list
    // but if the user is head we show only employee in the list
    @GetMapping("/get/department/{departmentId}/head-and-employee")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head')")
    public ResponseEntity<List<EmployeeAndHeadResponse>> getEmployeesAndHeadByDepartmentIdAccordingAutorization(
            @PathVariable Long departmentId, Authentication authentication){
        String currentUserRole = authentication.getAuthorities().iterator().next().getAuthority();
        return ResponseEntity.ok(employeeService.getHeadAndEmployeesByDepartmentId(departmentId,currentUserRole));
    }
    @GetMapping("/get/employee-and-head/response/according/authorization")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head')")
    public List<EmployeeAndHeadResponse> getAllHeadAndEmployeeListAccordingEmployeeStatus(Authentication authentication,
                                                                                          @RequestParam EmployeeStatus employeeStatus){
        String currentUserRole = authentication.getAuthorities().iterator().next().getAuthority().trim().replace("ROLE_","").toUpperCase();
        MyUserDetails userDetails = (MyUserDetails) authentication.getPrincipal();
        Long currentUserId = userDetails.getId();

        return employeeService.getAllHeadAndEmployeeListAccordingEmployeeStatus(currentUserRole,employeeStatus,currentUserId);
    }

    @GetMapping("/department/{departmentId}/task/{taskId}/reassigned/eligible/employees-head")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head')")
    public List<EmployeeAndHeadResponse> getEligibleEmployeesAndHeadForTaskReassignmentInDepartment(@PathVariable Long departmentId,@PathVariable Long taskId,Authentication authentication){
        String currentUserRole = authentication.getAuthorities().iterator().next().getAuthority().trim().replace("ROLE_","").toUpperCase();
        return employeeService.getEligibleEmployeesAndHeadForTaskReassignmentInDepartment(departmentId,taskId,currentUserRole);
    }


    @PatchMapping("/update/employee/{employeeId}/zone")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head')")
    public EmployeeRegisterResponse updateEmployeeZone(@PathVariable Long employeeId,@RequestParam EmployeeZone employeeZone){
        return employeeService.updateEmployeeZone(employeeId,employeeZone);
    }


    @GetMapping("/get/working/employee-list")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public List<EmployeeRegisterResponse> getAllWorkingEmployee(){
        return employeeService.getAllWorkingEmployee();
    }

}