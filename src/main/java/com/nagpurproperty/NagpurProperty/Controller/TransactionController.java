package com.nagpurproperty.NagpurProperty.Controller;



import com.nagpurproperty.NagpurProperty.DTO.TransactionDto.GetTransactionResponseAccordingCompanyId;
import com.nagpurproperty.NagpurProperty.DTO.TransactionDto.GetTransactionResponseAccordingParty;
import com.nagpurproperty.NagpurProperty.DTO.TransactionDto.TransactionResponse;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TransactionMode;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TransactionType;
import com.nagpurproperty.NagpurProperty.Service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.services.s3.endpoints.internal.Value;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api")
public class TransactionController {

    private TransactionService transactionService;

    @Autowired
    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }


    @PostMapping("/party/{partyId}/created-transaction")
    @PreAuthorize("hasRole('Admin')")
    public TransactionResponse createdTransaction(
            @RequestParam("amount")BigDecimal amount,
            @RequestParam("transactionType")TransactionType transactionType,
            @RequestParam("transactionMode")TransactionMode transactionMode,
            @RequestParam(value = "checkNo",required = false)String checkNo,
            @RequestParam(value = "onlineTransactionId",required = false)String onlineTransactionId,
            @RequestParam("remark")String remark,
            @RequestParam(value = "document",required = false)MultipartFile document,
            @RequestParam(value = "bankName",required = false) String bankName,
            @PathVariable Long partyId
    ){
        return transactionService.createdTransaction(amount,
                transactionType,transactionMode,checkNo,
                onlineTransactionId,remark,bankName,document,partyId);

    }


    @GetMapping("/party/{partyId}/transactions")
    @PreAuthorize("hasRole('Admin')")
    public GetTransactionResponseAccordingParty getTransactionAccordingPartyAndDate(
            @PathVariable Long partyId,
            @RequestParam String startingDate,
            @RequestParam String endingDate
    ){
        return transactionService.getTransactionAccordingPartyAndDate(partyId,startingDate,endingDate);
    }


    @GetMapping("/company/{companyId}/transactions")
    @PreAuthorize("hasRole('Admin')")
    public List<GetTransactionResponseAccordingCompanyId> getAllTransactionByCompanyIdAndAccordingDate(
            @PathVariable Long companyId,
            @RequestParam String startingDate,
            @RequestParam String endingDate
    ){
        return transactionService.getAllTransactionByCompanyIdAndAccordingDate(companyId,
                startingDate,endingDate);
    }

}