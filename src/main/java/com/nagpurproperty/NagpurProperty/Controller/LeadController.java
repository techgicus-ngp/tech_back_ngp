package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.LeadDto.RequestDto.AddLeadLogRequest;
import com.nagpurproperty.NagpurProperty.DTO.LeadDto.RequestDto.LeadResquestDto;
import com.nagpurproperty.NagpurProperty.DTO.LeadDto.RequestDto.UpdateLeadRequestDto;
import com.nagpurproperty.NagpurProperty.DTO.LeadDto.ResponseDto.LeadResponse;
import com.nagpurproperty.NagpurProperty.Entity.Lead;
import com.nagpurproperty.NagpurProperty.Entity.LeadLog;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.LeadCreatorType;
import com.nagpurproperty.NagpurProperty.Security.MyUserDetails;
import com.nagpurproperty.NagpurProperty.Service.AlertService;
import com.nagpurproperty.NagpurProperty.Service.LeadService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api")
//@PreAuthorize("hasAnyRole('Admin','Head','Employee')")
public class LeadController {
    @Autowired
    private LeadService leadService;
    @Autowired
    private AlertService alertService;

    private Logger logger = LoggerFactory.getLogger(LeadController.class);

    @PostMapping("/createLead")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head','Employee')")
    public ResponseEntity<Lead> createLaed(@RequestBody LeadResquestDto lead, Authentication authentication){
        MyUserDetails userDetails = (MyUserDetails) authentication.getPrincipal();
        Long currentUserId = userDetails.getId();
        String currentUserRole = authentication.getAuthorities().iterator().next().getAuthority().trim().replace("ROLE_","").toUpperCase();
        Lead createLead=leadService.createlead(lead,currentUserId,currentUserRole);
        return ResponseEntity.ok(createLead);
    }

    @GetMapping("/lead/alerts")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head','Employee')")
    public ResponseEntity<List<String>> getTodayAlerts() {
        List<String> alerts = alertService.getTodayAlerts();
        return ResponseEntity.ok(alerts);
    }


//    @PostMapping("/{id}/addLogs")
//    @PreAuthorize("hasAnyRole('Admin','Head','Employee')")
//    public ResponseEntity<Lead> addLogsToLead(@PathVariable Long id, @RequestBody List<LeadLog> leadLogs) {
//        logger.info("Inside the lead log");
//        Lead updatedLead = leadService.addLogsToLead(id, leadLogs);
//        return ResponseEntity.ok(updatedLead);
//    }


//    @PostMapping("/{id}/addLogs")
//    @PreAuthorize("hasAnyRole('Admin','Head','Employee')")
//    public ResponseEntity<Lead> addLogsToLead(@PathVariable Long id, @RequestBody LeadLog leadLogs) {
//        logger.info("Inside the lead log");
//        Lead updatedLead = leadService.addLogsToLead(id, leadLogs);
//        return ResponseEntity.ok(updatedLead);
//    }

    @PostMapping("/{id}/addLogs")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head','Employee')")
    public ResponseEntity<Lead> addLogsToLead(@PathVariable Long id, @RequestBody AddLeadLogRequest leadLogs) {
        logger.info("Inside the lead log");
        Lead updatedLead = leadService.addLogsToLead(id, leadLogs);
        return ResponseEntity.ok(updatedLead);
    }

    @GetMapping("/getAllLead")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head','Employee')")
    public ResponseEntity<List<Lead>> getAllLead(){
        List<Lead> AllLead=leadService.getAllLead();
        return ResponseEntity.ok(AllLead);
    }
    @GetMapping("/AllLeadByProjectId/{projectId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head','Employee')")
    public ResponseEntity<List<Lead>> getLeadsByProjectId(@PathVariable Long projectId) {
        List<Lead> leads = leadService.getLeadsByProjectId(projectId);
        return ResponseEntity.ok(leads);
    }


    @GetMapping("/AllLeadById/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head','Employee')")
    public ResponseEntity<LeadResponse> getLeadById(@PathVariable Long id){
        LeadResponse leadById= leadService.getLeadById(id);
        return ResponseEntity.ok(leadById);
    }


//    @PutMapping("/updateLead/{id}")
//    @PreAuthorize("hasAnyRole('Admin','Head','Employee')")
//    public ResponseEntity<Lead> updateLead(@PathVariable Long id,@RequestBody LeadResquestDto updatelead){
//        Lead updateLead=leadService.updateLead(id,updatelead);
//        return ResponseEntity.ok(updateLead);
//
//    }

    @PutMapping("/updateLead/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head','Employee')")
    public ResponseEntity<Lead> updateLead(@PathVariable Long id,@RequestBody UpdateLeadRequestDto updatelead){
        Lead updateLead=leadService.updateLead(id,updatelead);
        return ResponseEntity.ok(updateLead);

    }

    @DeleteMapping("/deleteLead/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head','Employee')")
    public ResponseEntity<String> deleteLead(@PathVariable Long id) {
        boolean isDeleted = leadService.deleteLead(id);
        if (isDeleted) {
            return ResponseEntity.ok("Lead deleted successfully.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Lead not found.");
        }
    }


    @GetMapping("/get-all-lead/by/project/{projectId}/user/{userId}/and/{userRole}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head','Employee')")
    public ResponseEntity<List<LeadResponse>> getLeadsByUserIdAndUserRole(@PathVariable Long projectId, @PathVariable Long userId,
                                                                          @PathVariable LeadCreatorType userRole){
        logger.info("project id : "+projectId);
        logger.info("user id : "+userId);
        logger.info("user role : "+userRole);
        return ResponseEntity.ok(leadService.getLeadsByUserIdAndUserRole(userId,userRole,projectId));
    }


    @GetMapping("/get/user/{userId}/{userRole}/today/leads")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head','Employee')")
    public ResponseEntity<List<Lead>> todayLeadsByUserIdAndUserRole(@PathVariable Long userId,
                                                                    @PathVariable LeadCreatorType userRole){

        return ResponseEntity.ok(leadService.todayLeadsByUserIdAndUserRole(userId,userRole));
    }





}