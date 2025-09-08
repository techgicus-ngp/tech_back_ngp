package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.LandDto.AddPartnersToLandRequest;
import com.nagpurproperty.NagpurProperty.DTO.LandDto.LandRequestDto;
import com.nagpurproperty.NagpurProperty.DTO.LandDto.LandResponseDto;
import com.nagpurproperty.NagpurProperty.DTO.LandDto.LandTransactions.LandTransactionDto;
import com.nagpurproperty.NagpurProperty.DTO.OwnerDto.OwnerWithTransactionsDto;
import com.nagpurproperty.NagpurProperty.DTO.PartnerDto.PartnerRequestDto;
import com.nagpurproperty.NagpurProperty.DTO.PartnerDto.PartnerWithTransactionsDto;
import com.nagpurproperty.NagpurProperty.DTO.PurchaserDto.PurchaserWithTransactionsDto;
import com.nagpurproperty.NagpurProperty.Entity.Land;
import com.nagpurproperty.NagpurProperty.Entity.LandTransaction;
import com.nagpurproperty.NagpurProperty.Exception.ApiErrorResponse;
import com.nagpurproperty.NagpurProperty.Service.LandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api")
public class LandController {

    @Autowired
    private LandService landService;


    @PostMapping("/createLand")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<Land> createLand(@RequestBody LandRequestDto landRequestDto){
     Land createLand =landService.createLand(landRequestDto);
     return ResponseEntity.status(HttpStatus.CREATED).body(createLand);
    }

    @GetMapping("/AllLand")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<List<LandResponseDto>> getAllLand() {
        List<LandResponseDto> allLands = landService.getAllLand();
        return ResponseEntity.ok(allLands);
    }


    @GetMapping("/Land/{id}")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<LandResponseDto> getLandById(@PathVariable Long id) {
        LandResponseDto landDto = landService.getLandById(id);
        return ResponseEntity.ok(landDto);
    }


    @DeleteMapping("/Land/{id}")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<ApiErrorResponse> deleteLand(@PathVariable Long id) {
        landService.deleteLand(id);
        ApiErrorResponse response = new ApiErrorResponse(
                HttpStatus.OK.value(),
                "Land with ID " + id + " has been deleted successfully."
        );
        return ResponseEntity.ok(response);
    }

    @PutMapping("/updateLand/{id}")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<Land> updateLand(@PathVariable Long id, @RequestBody LandRequestDto landRequestDto) {
        Land updatedLand = landService.updateLand(id, landRequestDto);
        return ResponseEntity.ok(updatedLand);
    }
    @PostMapping("/lands/{landId}/partners")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<Land> addPartnersToLand(
            @PathVariable Long landId,
            @RequestBody AddPartnersToLandRequest request) {
        Land updatedLand = landService.addExistingPartnersToLand(landId, request.getPartnerIds());
        return ResponseEntity.ok(updatedLand);
    }

    @DeleteMapping("/lands/{landId}/partners/{partnerId}")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<ApiErrorResponse> removePartnerFromLand(
            @PathVariable Long landId,
            @PathVariable Long partnerId) {

        landService.removePartnerFromLand(landId, partnerId);

        ApiErrorResponse response = new ApiErrorResponse(
                HttpStatus.OK.value(),
                "Partner with ID " + partnerId + " removed from Land with ID " + landId
        );
        return ResponseEntity.ok(response);
    }



//    @PostMapping("/addpayment/partner/{partnerId}/land/{landId}")
//    @PreAuthorize("hasRole('Admin')")
//    public ResponseEntity<LandTransaction> addPaymentPartner(
//            @RequestBody LandTransactionDto landTransactionDto,
//            @PathVariable Long partnerId,
//            @PathVariable Long landId) {
//
//        LandTransaction landTransaction = landService.addPaymentPartner(landTransactionDto, partnerId, landId);
//        return ResponseEntity.status(HttpStatus.CREATED).body(landTransaction);
//    }

    @PostMapping("/addpayment/partner/{partnerId}/land/{landId}")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<LandTransaction> addPaymentPartner(
            @RequestBody LandTransactionDto landTransactionDto,
            @PathVariable Long partnerId,
            @PathVariable Long landId,
            @RequestParam String nextPaymentDate,
            @RequestParam BigDecimal nextPaymentAmount,
            @RequestParam String remark) {

        LandTransaction landTransaction = landService.addPaymentPartner(landTransactionDto, partnerId, landId,nextPaymentDate,nextPaymentAmount,remark);
        return ResponseEntity.status(HttpStatus.CREATED).body(landTransaction);
    }

    @PostMapping("/addpayment/purchaser/{purchaserId}/land/{landId}")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<LandTransaction> addPaymentToPurchaser(
            @RequestBody LandTransactionDto landTransactionDto,
            @PathVariable Long purchaserId,
            @PathVariable Long landId
    ) {
        LandTransaction landTransaction = landService.addPaymentToPurchaser(landTransactionDto, purchaserId, landId);
        return ResponseEntity.status(HttpStatus.CREATED).body(landTransaction);
    }

    @PostMapping("/addpayment/owner/{ownerId}/land/{landId}")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<LandTransaction> addPaymentToOwner(
            @RequestBody LandTransactionDto landTransactionDto,
            @PathVariable Long ownerId,
            @PathVariable Long landId
    ) {
        LandTransaction landTransaction = landService.addPaymentToOwner(landTransactionDto, ownerId, landId);
        return ResponseEntity.status(HttpStatus.CREATED).body(landTransaction);
    }

    @GetMapping("/land/{id}/partners-with-transactions")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<List<PartnerWithTransactionsDto>> getPartnersWithTransactions(@PathVariable Long id) {
        List<PartnerWithTransactionsDto> partners = landService.getPartnerTransactions(id);
        return ResponseEntity.ok(partners);
    }
    @GetMapping("/land/{id}/purchaser-with-transactions")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<List<PurchaserWithTransactionsDto>> getPurchaserWithTransactions(@PathVariable Long id){
        List<PurchaserWithTransactionsDto> purchaser=landService.getPurchaserTransactions(id);
        return ResponseEntity.ok(purchaser);
    }
    @GetMapping("/land/{id}/owner-with-transactions")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<List<OwnerWithTransactionsDto>> getOwnerWithTransactions(@PathVariable Long id) {
        List<OwnerWithTransactionsDto> owner = landService.getOwnerTransactions(id);
        return ResponseEntity.ok(owner);
    }

//    @PutMapping("/UpdatePartner/payment/{transactionId}")
//    @PreAuthorize("hasRole('Admin')")
//    public ResponseEntity<LandTransaction> updatePayment(@RequestBody LandTransactionDto landTransactionDto, @PathVariable Long transactionId) {
//        LandTransaction updatedTransaction = landService.updatePayment(landTransactionDto, transactionId);
//        return ResponseEntity.ok(updatedTransaction);
//    }

    @PutMapping("/editpayment/All/{transactionId}")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<LandTransaction> updatePartnerPayment(
            @PathVariable Long transactionId,
            @RequestBody LandTransactionDto dto) {

        LandTransaction updatedTransaction = landService.updatePartnerPayment(transactionId, dto);
        return ResponseEntity.ok(updatedTransaction);
    }

    @DeleteMapping("/deletepayment/{transactionId}")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<ApiErrorResponse> deleteLandTransaction(@PathVariable Long transactionId) {
        landService.deleteLandTransaction(transactionId);
        ApiErrorResponse response = new ApiErrorResponse(
                HttpStatus.OK.value(),
                "Transaction with ID " + transactionId + " has been deleted successfully."
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/landtransaction/{id}")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<LandTransaction> getLandTransactionById(@PathVariable Long id) {
        LandTransaction transaction = landService.getLandTransactionById(id);
        return ResponseEntity.ok(transaction);
    }

}
