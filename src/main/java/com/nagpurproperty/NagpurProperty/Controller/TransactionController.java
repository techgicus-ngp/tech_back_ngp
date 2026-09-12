package com.nagpurproperty.NagpurProperty.Controller;



import com.nagpurproperty.NagpurProperty.DTO.TransactionDto.*;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TransactionMode;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TransactionType;
import com.nagpurproperty.NagpurProperty.Service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api")
public class TransactionController {

    private TransactionService transactionService;

    @Autowired
    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }


    @PostMapping("/create/transaction")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Accountant')")
    public ResponseEntity<TransactionResponse> createTransaction(
            @RequestParam Double amount,
            @RequestParam TransactionType transactionType,
            @RequestParam TransactionMode transactionMode,
            @RequestParam(required = false) String checkNo,
            @RequestParam(required = false) String onlineTransactionId,
            @RequestParam(required = false) String remark,
            @RequestParam(value = "document",required = false) MultipartFile document,
            @RequestParam Long partyId,
            @RequestParam Long bankDetailId,
            @RequestParam LocalDate transactionDate
            ){
      return ResponseEntity.ok(transactionService.createTransaction(amount,
              transactionType,transactionMode,checkNo,onlineTransactionId,remark,
              document,partyId,bankDetailId,transactionDate));
    }



    @GetMapping("/bank/{bankId}/transaction/according/dates")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Accountant')")
    public ResponseEntity<List<TransactionResponseWithPartyDetails>> getStartingDateAndEndingDateTransactionByBankId(
            @PathVariable Long bankId,
            @RequestParam(defaultValue = "#{T(java.time.LocalDate).now().toString()}")LocalDate startingDate,
            @RequestParam(defaultValue = "#{T(java.time.LocalDate).now().toString()}")LocalDate endingDate
    ){
        return ResponseEntity.ok(transactionService.getStartDateAndEndDateTransactionByBankId(bankId,startingDate,endingDate));
    }

    @GetMapping("/party/{partyId}/transaction/according/dates")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Accountant')")
    public ResponseEntity<List<TransactionResponseWithBankDetails>> getStartingDateAndEndingDateTransactionByPartyId(
            @PathVariable Long partyId,
            @RequestParam(defaultValue = "#{T(java.time.LocalDate).now().toString()}")LocalDate startingDate,
            @RequestParam(defaultValue = "#{T(java.time.LocalDate).now().toString()}")LocalDate endingDate
    ){
        return ResponseEntity.ok(transactionService.getStartDateAndEndDateTransactionByPartyId(partyId,startingDate,endingDate));
    }

    @GetMapping("/get/all/transaction/according/dates")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Accountant')")
    public ResponseEntity<List<TransactionResponseWithBankDetailAndPartDetail>> getStartingDateAndEndingDateTransactions(
            @RequestParam(defaultValue = "#{T(java.time.LocalDate).now().toString()}")LocalDate startingDate,
            @RequestParam(defaultValue = "#{T(java.time.LocalDate).now().toString()}")LocalDate endingDate
    ){
        return ResponseEntity.ok(transactionService.getStartDateAndEndDateAllTransaction(startingDate,endingDate));
    }


    @GetMapping("/bank/{bankId}/transaction/summary/according")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Accountant')")
    public ResponseEntity<List<BankTransactionSummary>> getBankTransactionSummaryAccordStatingAndEndingDate(
            @PathVariable Long bankId, @RequestParam(defaultValue = "#{T(java.time.LocalDate).now().toString()}") LocalDate startingDate,
            @RequestParam(defaultValue = "#{T(java.time.LocalDate).now().toString()}") LocalDate endingDate
    ) {
        return ResponseEntity.ok(transactionService.getBankTransactionSummaryAccordingStaringAndEndingDate(
                bankId, startingDate, endingDate
        ));
    }


    @GetMapping("/transaction/{transactionId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Accountant')")
    public ResponseEntity<TransactionResponse> getTransactionById(@PathVariable Long transactionId){
        return ResponseEntity.ok(transactionService.getTransactionById(transactionId));
    }


    @PutMapping("/transaction/{transactionId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Accountant')")
    public ResponseEntity<TransactionResponse> updateTransactionById(@PathVariable Long transactionId,
                                                                     @RequestParam Double amount,
                                                                     @RequestParam TransactionType transactionType,
                                                                     @RequestParam TransactionMode transactionMode,
                                                                     @RequestParam(required = false) String checkNo,
                                                                     @RequestParam(required = false) String onlineTransactionId,
                                                                     @RequestParam(required = false) String remark,
                                                                     @RequestParam(value = "document",required = false) MultipartFile document,
                                                                     @RequestParam LocalDate transactionDate){
        return ResponseEntity.ok(transactionService.updateTransactionById(
                transactionId,amount,transactionType,transactionMode,checkNo,onlineTransactionId,remark,document,
                transactionDate));
    }


    @DeleteMapping("/transaction/{transactionId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Accountant')")
    public ResponseEntity<String> deleteTransactionById(@PathVariable Long transactionId){
        return ResponseEntity.ok(transactionService.deleteTransactionById(transactionId));
    }


//    @PostMapping("/party/{partyId}/created-transaction")
//    @PreAuthorize("hasRole('Admin')")
//    public TransactionResponse createdTransaction(
//            @RequestParam("amount")BigDecimal amount,
//            @RequestParam("transactionType")TransactionType transactionType,
//            @RequestParam("transactionMode")TransactionMode transactionMode,
//            @RequestParam(value = "checkNo",required = false)String checkNo,
//            @RequestParam(value = "onlineTransactionId",required = false)String onlineTransactionId,
//            @RequestParam("remark")String remark,
//            @RequestParam(value = "document",required = false)MultipartFile document,
//            @RequestParam(value = "bankName",required = false) String bankName,
//            @PathVariable Long partyId
//    ){
//        return transactionService.createdTransaction(amount,
//                transactionType,transactionMode,checkNo,
//                onlineTransactionId,remark,bankName,document,partyId);
//
//    }
//
//
//    @GetMapping("/party/{partyId}/transactions")
//    @PreAuthorize("hasRole('Admin')")
//    public GetTransactionResponseAccordingParty getTransactionAccordingPartyAndDate(
//            @PathVariable Long partyId,
//            @RequestParam String startingDate,
//            @RequestParam String endingDate
//    ){
//        return transactionService.getTransactionAccordingPartyAndDate(partyId,startingDate,endingDate);
//    }
//
//
//    @GetMapping("/company/{companyId}/transactions")
//    @PreAuthorize("hasRole('Admin')")
//    public List<GetTransactionResponseAccordingCompanyId> getAllTransactionByCompanyIdAndAccordingDate(
//            @PathVariable Long companyId,
//            @RequestParam String startingDate,
//            @RequestParam String endingDate
//    ){
//        return transactionService.getAllTransactionByCompanyIdAndAccordingDate(companyId,
//                startingDate,endingDate);
//    }

}