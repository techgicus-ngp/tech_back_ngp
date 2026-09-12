package com.nagpurproperty.NagpurProperty.Controller;


import com.nagpurproperty.NagpurProperty.DTO.AdvanceDto.AdvanceRequestDto;
import com.nagpurproperty.NagpurProperty.DTO.AdvanceDto.AdvanceRequestResponseDto;
import com.nagpurproperty.NagpurProperty.DTO.AdvanceDto.AdvanceRequestReviewDto;
import com.nagpurproperty.NagpurProperty.DTO.EngineerLeaveDto.PaginatedResponse;
import com.nagpurproperty.NagpurProperty.Entity.EngineerAdvanceRequest;
import com.nagpurproperty.NagpurProperty.Security.MyUserDetails;
import com.nagpurproperty.NagpurProperty.Service.EngineerAdvanceRequestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api")
@Slf4j
@RequiredArgsConstructor
public class EngineerAdvanceController {

      private final EngineerAdvanceRequestService advanceRequestService;


      @PostMapping("/engineer/{engineerId}/submit/advance-request")
      @PreAuthorize("hasRole('Engineer')")
      public ResponseEntity<AdvanceRequestResponseDto> submitAdvanceRequest(@PathVariable Long engineerId,
                                                                         @Valid @RequestBody AdvanceRequestDto advanceRequestDto){
          return ResponseEntity.ok(advanceRequestService.submitAdvanceRequest(advanceRequestDto,engineerId));
      }

      @GetMapping("/engineer/{engineerId}/advance-request")
      @PreAuthorize("hasAnyRole('Admin','SuperEngineer','Engineer')")
      public ResponseEntity<PaginatedResponse<AdvanceRequestResponseDto>> advanceRequestByEngineerId(@PathVariable Long engineerId,
                                                                                                     @RequestParam(defaultValue = "0")int page,
                                                                                                     @RequestParam(defaultValue = "10")int size){
          return ResponseEntity.ok(advanceRequestService.getMyAdvanceRequests(engineerId,page,size));
      }


      @GetMapping("/advance-request/{advanceId}/details")
      @PreAuthorize("hasAnyRole('Admin','SuperEngineer','Engineer')")
      public ResponseEntity<AdvanceRequestResponseDto> getAdvanceDetailById(@PathVariable Long advanceId){
            return ResponseEntity.ok(advanceRequestService.getAdvanceRequestById(advanceId));
      }


      @GetMapping("/pending/advance-request")
      @PreAuthorize("hasAnyRole('Admin','SuperEngineer')")
      public ResponseEntity<PaginatedResponse<AdvanceRequestResponseDto>> getAllPendingAdvance(@RequestParam(defaultValue = "0") int page,
                                                                                               @RequestParam(defaultValue = "10")int size){
            return ResponseEntity.ok(advanceRequestService.getAdvancePendingRequest(page,size));
      }


      @PutMapping("/advance-request/{advanceId}")
      @PreAuthorize("hasRole('Engineer')")
      public ResponseEntity<AdvanceRequestResponseDto> updateAdvanceById(@PathVariable Long advanceId,
                                                                        @Valid  @RequestBody AdvanceRequestDto dto,
                                                                         Authentication authentication){
            Long currentUserId = ((MyUserDetails) authentication.getPrincipal()).getId();

            return ResponseEntity.ok(advanceRequestService.updateAdvanceById(advanceId,dto,currentUserId));
      }


      @DeleteMapping("/advance-request/{advanceId}")
      @PreAuthorize("hasRole('Engineer')")
      public ResponseEntity<String> deleteAdvanceById(@PathVariable Long advanceId,Authentication authentication){
            Long currentUserId = ((MyUserDetails) authentication.getPrincipal()).getId();
            return ResponseEntity.ok(advanceRequestService.deleteAdvanceById(advanceId,currentUserId));
      }



      @GetMapping("/engineers/advances-request")
      @PreAuthorize("hasAnyRole('Admin','SuperEngineer')")
      public PaginatedResponse<AdvanceRequestResponseDto> getAllAdvanceByFilter(@RequestParam(required = false) Long engineerId,
                                                                                @RequestParam(required = false) EngineerAdvanceRequest.AdvanceStatus advanceStatus,
                                                                                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate fromDate,
                                                                                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate toDate,
                                                                                @RequestParam(defaultValue = "0")int page,
                                                                                @RequestParam(defaultValue = "10")int size){
          return advanceRequestService.getAllAdvanceRequest(advanceStatus,engineerId,fromDate,toDate,page,size);
      }


      @PutMapping("/review/engineer/advance-request/{advanceId}")
      @PreAuthorize("hasAnyRole('Admin','SuperEngineer')")
      public ResponseEntity<AdvanceRequestResponseDto> reviewAdvance(@PathVariable Long advanceId,
                                                                    @Valid @RequestBody AdvanceRequestReviewDto dto,
                                                                     @RequestParam Long reviewerId,
                                                                     @RequestParam String reviewerRole){
            return ResponseEntity.ok(advanceRequestService.reviewAdvanceRequest(advanceId,dto,reviewerId,reviewerRole));
      }


}
