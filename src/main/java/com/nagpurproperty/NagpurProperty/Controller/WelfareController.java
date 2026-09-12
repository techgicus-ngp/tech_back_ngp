package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.EngineerLeaveDto.PaginatedResponse;
import com.nagpurproperty.NagpurProperty.DTO.welfareDto.*;
import com.nagpurproperty.NagpurProperty.Entity.WelfareWithdrawalRequest;
import com.nagpurproperty.NagpurProperty.Security.MyUserDetails;
import com.nagpurproperty.NagpurProperty.Service.WelfareService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/welfare")
@RequiredArgsConstructor
public class WelfareController {

    private final WelfareService welfareService;


    @PostMapping("/money-withdrwal/request")
    @PreAuthorize("hasRole('Engineer')")
    public ResponseEntity<WelfareWithdrawalResponse> createWithdrawalRequest(
            @Valid @RequestBody WelfareWithdrawalRequestDto dto, Authentication authentication) {

        Long userId = ((MyUserDetails) authentication.getPrincipal()).getId();
        return ResponseEntity.ok(
                welfareService.createWithdrawalRequest(dto,userId));

    }


    @PutMapping("/money-withdrwal/request/{welfareRequestId}/review")
    @PreAuthorize("hasAnyRole('Admin','SuperEngineer')")
    public ResponseEntity<WelfareWithdrawalResponse> reviewWithdrawalRequest(@RequestParam Long reviewerId,
                                                                             @RequestParam String reviewerRole,
                                                                             @RequestParam WelfareWithdrawalRequest.RequestStatus status,
                                                                             @RequestParam(required = false)String remark,
                                                                             @PathVariable Long welfareRequestId){
        return ResponseEntity.ok(welfareService.reviewWelfareWithdrawalRequest(welfareRequestId,reviewerId,reviewerRole,remark,status));
    }


    @GetMapping("/engineer/{engineerId}/money-withdrwal/request")
    @PreAuthorize("hasAnyRole('Admin','SuperEngineer','Engineer')")
    public ResponseEntity<List<WelfareWithdrawalResponse>> getAllMyWithdrawalRequest(@PathVariable Long engineerId){
        return ResponseEntity.ok(welfareService.myAllWithdrawalRequest(engineerId));
    }

    @GetMapping("/money-withdrwal/requests")
    @PreAuthorize("hasAnyRole('Admin','SuperEngineer')")
    public ResponseEntity<PaginatedResponse<WelfareWithdrawalResponse>> getAllRequestByFilter(@RequestParam(required = false) Long engineerId,
                                                                                              @RequestParam(required = false)@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate fromDate,
                                                                                              @RequestParam(required = false)@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate toDate,
                                                                                              @RequestParam(required = false)WelfareWithdrawalRequest.RequestStatus status,
                                                                                              @RequestParam(defaultValue = "0")int page,
                                                                                              @RequestParam(defaultValue = "10")int size){
        return ResponseEntity.ok(welfareService.getAllWithdrawalRequestByFilter(engineerId,fromDate,toDate,status,page,size));
    }


    @GetMapping("/engineer/{engineerId}/transaction")
    @PreAuthorize("hasAnyRole('Admin','SuperEngineer','Engineer')")
    public ResponseEntity<PaginatedResponse<WelfareTransactionResponse>> getEngineerTransactionHistory(@PathVariable Long engineerId,
                                                                                                       @RequestParam(defaultValue = "0")int page,
                                                                                                       @RequestParam(defaultValue = "10")int size){
        return ResponseEntity.ok(welfareService.getMyWelfareTransactions(engineerId,page,size));
    }


    @GetMapping("/all-engineer/summary")
    @PreAuthorize("hasAnyRole('Admin','SuperEngineer')")
    public List<WelfareSummaryResponse> getAllEngineerWelfareSummary(){
        return welfareService.getAllEngineerWelfareSummary();
    }


    @GetMapping("/engineer/{engineerId}/summary")
    @PreAuthorize("hasAnyRole('Admin','SuperEngineer','Engineer')")
    public WelfareSummaryResponse getWelfareSummaryByEngineerId(@PathVariable Long engineerId){
        return welfareService.myWelfareSummary(engineerId);
    }

}
