package com.nagpurproperty.NagpurProperty.Controller;



import com.nagpurproperty.NagpurProperty.DTO.BankDetailDto.BankDetailRequest;
import com.nagpurproperty.NagpurProperty.DTO.BankDetailDto.BankDetailResponse;
import com.nagpurproperty.NagpurProperty.DTO.BankDetailDto.BankDetailResponseWithTodayTrasactionSummary;
import com.nagpurproperty.NagpurProperty.Service.BankDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class BankDetailController {

    private BankDetailService bankDetailService;

    @Autowired
    public BankDetailController(BankDetailService bankDetailService) {
        this.bankDetailService = bankDetailService;
    }


    @PostMapping("/add/bank-detail")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<BankDetailResponseWithTodayTrasactionSummary> addBankDetail(@RequestBody BankDetailRequest bankDetailRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(bankDetailService.addBankDetails(bankDetailRequest));
    }


    @GetMapping("/bank-detail/{bankDetailId}")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<BankDetailResponseWithTodayTrasactionSummary> getBankDetailById(@PathVariable Long bankDetailId){
        return ResponseEntity.ok(bankDetailService.getBankDetailsById(bankDetailId));
    }



    @PutMapping("/bank-detail/{bankDetailId}")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<BankDetailResponseWithTodayTrasactionSummary> updaeBankDetailById(@PathVariable Long bankDetailId,
                                                                                            @RequestBody BankDetailRequest bankDetailRequest){
        return ResponseEntity.ok(bankDetailService.updateBankDetailById(bankDetailId,bankDetailRequest));
    }

    @DeleteMapping("/bank-detail/{bankDetailId}")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<String> deleteBankDetailById(@PathVariable Long bankDetailId){
        return ResponseEntity.ok(bankDetailService.deleteBankDetailById(bankDetailId));
    }


    @GetMapping("/get/all/bank-detail/with/today-transaction/summary")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<List<BankDetailResponseWithTodayTrasactionSummary>> getAllBankDetailWithTodayTransactionSummary(){
        return ResponseEntity.ok(bankDetailService.getAllBankDetailWithTodayTransactionSummary());
    }


    @GetMapping("/get/bank-details/list")
    @PreAuthorize("hasRole('Admin')")
    public List<BankDetailResponse> gelAllBankDetailList(){
        return bankDetailService.getAllBankDetails();
    }
}
