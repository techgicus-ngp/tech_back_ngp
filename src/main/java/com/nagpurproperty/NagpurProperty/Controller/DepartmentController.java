package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.request.DepartmentRequest;
import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.DepartmentResponse;
import com.nagpurproperty.NagpurProperty.Security.MyUserDetails;
import com.nagpurproperty.NagpurProperty.Service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.List;

@RestController
@RequestMapping("/api")
public class DepartmentController {

    private DepartmentService departmentService;

    @Autowired
    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }


    @PostMapping("/create-department")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head')")
    public ResponseEntity<?> createDepartment(@RequestBody DepartmentRequest departmentRequest){
      return ResponseEntity.ok(departmentService.createDepartment(departmentRequest));
    }


    @GetMapping("/get-all-department")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head')")
    public List<DepartmentResponse> getAllDepartment(Authentication authentication){
        MyUserDetails myUserDetails = (MyUserDetails) authentication.getPrincipal();

        Long currentUserId = myUserDetails.getId();

        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
        List<String> roles = authorities.stream()
                .map(GrantedAuthority::getAuthority)
                .map(role-> role.replace("ROLE_",""))
                .toList();

        String currentUserRole = roles.isEmpty() ? null : roles.get(0).trim().toUpperCase();

        return departmentService.getAllDepartment(currentUserRole,currentUserId);
    }

    @GetMapping("/get/department/{departmentId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head')")
    public DepartmentResponse getDepartmentById(@PathVariable Long departmentId){
        return departmentService.getDepartmentById(departmentId);
    }


    @PutMapping("/update/department/{departmentId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head')")
    public DepartmentResponse updateDepartment(@PathVariable Long departmentId,@RequestBody DepartmentRequest departmentRequest){
        return departmentService.updateDepartment(departmentId,departmentRequest);
    }
}