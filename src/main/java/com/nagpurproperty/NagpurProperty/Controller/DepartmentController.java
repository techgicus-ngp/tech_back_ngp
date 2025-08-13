package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.request.DepartmentRequest;
import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.DepartmentResponse;
import com.nagpurproperty.NagpurProperty.Service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@PreAuthorize("hasAnyRole('Admin','Head')")
public class DepartmentController {

    private DepartmentService departmentService;

    @Autowired
    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }


    @PostMapping("/create-department")
    public ResponseEntity<?> createDepartment(@RequestBody DepartmentRequest departmentRequest){
      return ResponseEntity.ok(departmentService.createDepartment(departmentRequest));
    }


    @GetMapping("/get-all-department")
    public List<DepartmentResponse> getAllDepartment(){
        return departmentService.getAllDepartment();
    }

    @GetMapping("/get/department/{departmentId}")
    public DepartmentResponse getDepartmentById(@PathVariable Long departmentId){
        return departmentService.getDepartmentById(departmentId);
    }


    @PutMapping("/update/department/{departmentId}")
    public DepartmentResponse updateDepartment(@PathVariable Long departmentId,@RequestBody DepartmentRequest departmentRequest){
        return departmentService.updateDepartment(departmentId,departmentRequest);
    }
}