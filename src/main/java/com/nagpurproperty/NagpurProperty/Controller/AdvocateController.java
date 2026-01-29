package com.nagpurproperty.NagpurProperty.Controller;


import com.nagpurproperty.NagpurProperty.DTO.AdvocateDto.AdvocateRequest;
import com.nagpurproperty.NagpurProperty.DTO.AdvocateDto.AdvocateResponse;
import com.nagpurproperty.NagpurProperty.Service.AdvocateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class AdvocateController {

     private AdvocateService advocateService;

    @Autowired
    public AdvocateController(AdvocateService advocateService) {
        this.advocateService = advocateService;
    }


    @PostMapping("/create-advocate")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<AdvocateResponse> createdAdvocate(@RequestBody AdvocateRequest advocateRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(advocateService.createdAdvocate(advocateRequest));
    }

    @GetMapping("/get/advocate-list")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Employee')")
    public List<AdvocateResponse> getAllAdvocateByFilter(@RequestParam(required = false) Boolean advocateStatus){
        return advocateService.getAllAdvocateByFilter(advocateStatus);
    }


    @GetMapping("/advocate/{advocateId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public AdvocateResponse getAdvocateById(@PathVariable Long advocateId){
        return advocateService.getAdvocateById(advocateId);
    }

    @PutMapping("/advocate/{advocateId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public AdvocateResponse updateAdvocateById(@PathVariable Long advocateId,@RequestBody AdvocateRequest advocateRequest,
     @RequestParam Boolean advocateStatus){
       return advocateService.updateAdvocateById(advocateId,advocateRequest,advocateStatus);
    }

    @DeleteMapping("/advocate/{advocateId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public String deleteAdvocateById(@PathVariable Long advocateId){
       return advocateService.deleteAdvocateById(advocateId);
    }
}
