package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.HeadDto.HeadRequest;
import com.nagpurproperty.NagpurProperty.DTO.HeadDto.HeadResponse;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeZone;
import com.nagpurproperty.NagpurProperty.Repository.RoleDao;
import com.nagpurproperty.NagpurProperty.Service.HeadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class HeadController {

    private HeadService headService;

    @Autowired
    public HeadController(HeadService headService) {
        this.headService = headService;
    }


    @PostMapping("/department/{departmentId}/register-head")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<HeadResponse> registerHeadInDepartment(@PathVariable Long departmentId,
                                                              @RequestBody HeadRequest headRequest){
       return ResponseEntity.ok(headService.registerHeadInDepartment(departmentId,headRequest));
    }


    @GetMapping("/get/department/{departmentId}/heads")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<List<HeadResponse>> getHeadsByDepartmentId(@PathVariable Long departmentId){
        return ResponseEntity.ok(headService.getHeadsByDepartmentId(departmentId));
    }

    @GetMapping("/get/heads")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<List<HeadResponse>> getAllHead(){
        return ResponseEntity.ok(headService.getAllHead());
    }


    @GetMapping("/get/head/{headId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<HeadResponse> getHeadById(@PathVariable Long headId){
        return ResponseEntity.ok(headService.getHeadById(headId));
    }


    @PutMapping("/update/head/{headId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<HeadResponse> updateHeadById(@PathVariable Long headId,@RequestBody HeadRequest headRequest){
       return ResponseEntity.ok(headService.updateHeadById(headId,headRequest));
    }


    @DeleteMapping("/delete/head/{headId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<String> deleteHeadById(@PathVariable Long headId){
        return ResponseEntity.ok(headService.deleteHeadById(headId));
    }


    @PatchMapping("/update/head/{headId}/zone")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<HeadResponse> updateHeadZone(@PathVariable Long headId, @RequestParam EmployeeZone headZone){
        return ResponseEntity.ok(headService.updateHeadZone(headId,headZone));
    }
}