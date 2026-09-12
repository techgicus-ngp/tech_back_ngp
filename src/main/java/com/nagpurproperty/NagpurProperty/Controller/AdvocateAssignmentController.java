package com.nagpurproperty.NagpurProperty.Controller;


import com.nagpurproperty.NagpurProperty.DTO.AdvocateAssignmentDto.AdvocateAssignmentRequest;
import com.nagpurproperty.NagpurProperty.DTO.AdvocateAssignmentDto.AdvocateAssignmentResponse;
import com.nagpurproperty.NagpurProperty.DTO.AdvocateAssignmentFollowUpDto.AdvocateFollowUpRequest;
import com.nagpurproperty.NagpurProperty.DTO.AdvocateAssignmentFollowUpDto.AdvocateFollowUpResponse;
import com.nagpurproperty.NagpurProperty.DTO.AdvocateAssignmentFollowUpDto.UpcomingFollowUpResponse;
import com.nagpurproperty.NagpurProperty.Entity.AdvocateFollowUp;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.WorkStatus;
import com.nagpurproperty.NagpurProperty.Service.AdvocateAssignmentService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api")
public class AdvocateAssignmentController {

       private AdvocateAssignmentService advocateAssignmentService;

       private static final Logger log = LoggerFactory.getLogger(AdvocateAssignmentController.class);

    @Autowired
    public AdvocateAssignmentController(AdvocateAssignmentService advocateAssignmentService) {
        this.advocateAssignmentService = advocateAssignmentService;
    }


    @Operation(summary = "assign advocate worked to employee")
    @PostMapping(value = "/assign-advocate",consumes = {"multipart/form-data", "application/json"})
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<AdvocateAssignmentResponse> assignAdvocate(
            @RequestPart(value = "data") AdvocateAssignmentRequest assignmentRequest,
            @RequestPart(value = "img",required = false)MultipartFile img) throws IOException {
        return ResponseEntity.status(HttpStatus.CREATED).body(advocateAssignmentService.assignAdvocate(assignmentRequest,img));
    }

    // filter by work status -> PENDING, IN_PROGRESS, COMPLETED
    // if status is null it mean -> ALL advocate Assignment
    @Operation(summary = "get assignment list by status -> if status is null then get all assignment")
    @GetMapping("/advocate-assignment/list")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<Page<AdvocateAssignmentResponse>> getAllAdvocateAssignmentByFilter(
            @RequestParam(required = false)WorkStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size ){
//        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//        log.info("user name :"+auth.getName());
//        log.info("Authorities : "+auth.getAuthorities());
        return ResponseEntity.ok(advocateAssignmentService.getAllAdvocateAssignmentByFilter(status,page,size));
    }

    @Operation(summary = "get assignment by id")
    @GetMapping("/advocate-assignment/{advocateAssignmentId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public AdvocateAssignmentResponse getAdvocateAssignmentById(@PathVariable Long advocateAssignmentId){
        return advocateAssignmentService.getAdvocateAssignmentById(advocateAssignmentId);
    }

    @Operation(summary = "update assignment by id")
    @PutMapping(value = "/advocate-assignment/{advocateAssignmentId}",consumes = {"multipart/form-data", "application/json"})
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public AdvocateAssignmentResponse updateAdvocateAssignmentById(@PathVariable Long advocateAssignmentId,
                                                                   @RequestPart(value = "workDescription") String workDescription,
                                                                   @RequestPart(value = "img",required = false)MultipartFile img) throws IOException {
        return advocateAssignmentService.updateAdvocateAssignmentById(advocateAssignmentId,workDescription,img);
    }

    @Operation(summary = "delete assignment by id")
    @DeleteMapping("/advocate-assignment/{advocateAssignmentId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public String deleteAdvocateAssignmentById(@PathVariable Long advocateAssignmentId){
        return advocateAssignmentService.deleteAdvocateAssignment(advocateAssignmentId);
    }


    @Operation(summary = "get assignment list by employee id")
    @GetMapping("/employee/{employeeId}/advocate-assignment/list")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Employee')")
    public Page<AdvocateAssignmentResponse> getAdvocateAssignmentByEmployee(@PathVariable Long employeeId,@RequestParam(required = false)WorkStatus status,
                                                                            @RequestParam(defaultValue = "0") int page,
                                                                            @RequestParam(defaultValue = "10") int size){
        return advocateAssignmentService.getAdvocateAssignmentByEmployee(employeeId,status,page,size);

    }


    @Operation(summary = "get assignment list by advocate id")
    @GetMapping("/advocate/{advocateId}/advocate-assignment/list")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public Page<AdvocateAssignmentResponse> getAdvocateAssignmentByAdvocate(@PathVariable Long advocateId,@RequestParam(required = false)WorkStatus status,
                                                                            @RequestParam(defaultValue = "0") int page,
                                                                            @RequestParam(defaultValue = "10") int size){
        return advocateAssignmentService.getAdvocateAssignmentByAdvocate(advocateId,status,page,size);
    }


    @Operation(summary = "get assignment list by employee id and advocate id")
    @GetMapping("/emp/{employeeId}/advocate/{advocateId}/advocate-assignment/list")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Employee')")
    public Page<AdvocateAssignmentResponse> getAdvocateAssignmentByEmployeeAndAdvocate(@PathVariable Long employeeId,@PathVariable Long advocateId,
                                                                                       @RequestParam(required = false)WorkStatus status,
                                                                                       @RequestParam(defaultValue = "0") int page,
                                                                                       @RequestParam(defaultValue = "10") int size){
       return advocateAssignmentService.getAdvocateAssignmentByEmployeeAndAdvocate(employeeId,advocateId,status,page,size);
    }




//   @PatchMapping("/assignment/{assignmentId}/reassign-advocate")
//   @PreAuthorize("hasRole('Admin')")
//   public ResponseEntity<AdvocateAssignmentResponse> reassignAdvocate(@PathVariable Long assignmentId,
//                                                                      @RequestParam Long newAdvocateId,
//                                                                      @RequestParam(required = false)String reason){
//       return ResponseEntity.ok(advocateAssignmentService.reassignAdvocate(assignmentId,newAdvocateId,reason));
//   }


    @Operation(summary = "reassign the assignment to new employee")
    @PatchMapping("/assignment/{assignmentId}/reassign-employee")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<AdvocateAssignmentResponse> reassignEmployee(@PathVariable Long assignmentId,
                                                                       @RequestParam Long newEmployeeId,
                                                                       @RequestParam(required = false)String reason){
        return ResponseEntity.ok(advocateAssignmentService.reassignEmployee(assignmentId,newEmployeeId,reason));
    }


}
