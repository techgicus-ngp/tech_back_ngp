package com.nagpurproperty.NagpurProperty.Controller;


import com.nagpurproperty.NagpurProperty.DTO.AdvocateAssignmentFollowUpDto.*;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.WorkStatus;
import com.nagpurproperty.NagpurProperty.Security.MyUserDetails;
import com.nagpurproperty.NagpurProperty.Service.AdvocateFollowUpService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;

@RestController
@RequestMapping("/api")
public class AdvocateFollowUpController {

    private AdvocateFollowUpService advocateFollowUpService;

    @Autowired
    public AdvocateFollowUpController(AdvocateFollowUpService advocateFollowUpService) {
        this.advocateFollowUpService = advocateFollowUpService;
    }


    @Operation(summary = "add follow-up in the assignment")
    @PostMapping("/advocate-assignment/{assignmentId}/add/follow-up")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Employee')")
    public ResponseEntity<AdvocateFollowUpResponse> addFollowUp(@PathVariable Long assignmentId,
                                                                @Valid @RequestPart(value = "data") AdvocateFollowUpRequest advocateFollowUpRequest,
                                                                @RequestPart(value = "img") MultipartFile img,
                                                                Authentication authentication) throws IOException {
        MyUserDetails userDetails = (MyUserDetails) authentication.getPrincipal();
        Long currentUserId = userDetails.getId();
        return ResponseEntity.status(HttpStatus.CREATED).body(advocateFollowUpService.addFollowUp(assignmentId,advocateFollowUpRequest,currentUserId,img));
    }


    @Operation(summary = "get assignment follow-up list")
    @GetMapping("/advocate-assignment/{assignmentId}/follow-up/list")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Employee')")
    public Page<AdvocateFollowUpResponse> getFollowUpListByAssignmentId(@PathVariable Long assignmentId,
                                                                        @RequestParam(defaultValue = "0") int page,
                                                                        @RequestParam(defaultValue = "10") int size){
        return advocateFollowUpService.getFollowUpListByAssignment(assignmentId,page,size);
    }


    @Operation(summary = "get follow-up by id")
    @GetMapping("/follow-up/{followUpId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Employee')")
    public AdvocateFollowUpResponse getFollowUpById(@PathVariable Long followUpId){
        return advocateFollowUpService.getFollowUpById(followUpId);
    }


    @Operation(summary = "update follow-up by id")
    @PutMapping("/follow-up/{followUpId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public AdvocateFollowUpResponse updateFollowUpById(@PathVariable Long followUpId,
                                                       @Valid @RequestPart(value = "data") AdvocateFollowUpRequest followUpRequest,
                                                       @RequestPart(value = "img",required = false)MultipartFile img) throws IOException {
        return advocateFollowUpService.updateFollowUpById(followUpId,followUpRequest,img);
    }


    @Operation(summary = "delete follow-up by id")
    @DeleteMapping("/follow-up/{followUpId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<String> deleteFollowUpById(@PathVariable Long followUpId){
        return ResponseEntity.ok(advocateFollowUpService.deleteFollowUpById(followUpId));
    }


    @Operation(summary = "get upcoming follow list")
    @GetMapping("/upcoming-follow-ups")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Employee')")
    public ResponseEntity<Page<UpcomingFollowUpResponse>> getUpcomingFollowUps(
            @RequestParam(required = false,defaultValue = "TODAY") String period,
            @RequestParam(required = false) Long employeeId,
            @RequestParam(required = false) Long advocateId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate toDate,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size){
        return ResponseEntity.ok(advocateFollowUpService.getUpcomingFollowUps(period,employeeId,advocateId,toDate,page,size));
    }


    @Operation(summary = "get past follow up list")
    @GetMapping("/past-follow-ups")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Employee')")
    public ResponseEntity<Page<PastFollowUpResponse>> getPastFollowUps(
            @RequestParam(required = false,defaultValue = "TODAY") String period,
            @RequestParam(required = false) Long employeeId,
            @RequestParam(required = false) Long advocateId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate fromDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate toDate,
            @RequestParam(required = false)WorkStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size){
        return ResponseEntity.ok(advocateFollowUpService.getPastFollowUps(period,employeeId,advocateId,fromDate,toDate,page,size,status));
    }



//    @PatchMapping("/transfer-follow-up")
//    @PreAuthorize("hasRole('Admin')")
//    public void transferFollowUps(@RequestBody FollowUpTransferRequest request){
//         advocateFollowUpService.transferFollowUps(request);
//    }

}
