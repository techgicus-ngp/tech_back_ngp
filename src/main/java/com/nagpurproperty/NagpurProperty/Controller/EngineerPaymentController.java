package com.nagpurproperty.NagpurProperty.Controller;


import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.request.EngineerPaymentRequest;
import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.response.BulkMonthlyPaymentResponse;
import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.response.EngineerPaymentResponse;
import com.nagpurproperty.NagpurProperty.DTO.EngineerPaymentDto.EditPaymentRequest;
import com.nagpurproperty.NagpurProperty.DTO.EngineerPaymentDto.PaymentResponse;
import com.nagpurproperty.NagpurProperty.Security.MyUserDetails;
import com.nagpurproperty.NagpurProperty.Service.EngineerPaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/engineer")
public class EngineerPaymentController {

    private final EngineerPaymentService paymentService;

    @Autowired
    public EngineerPaymentController(EngineerPaymentService paymentService) {
        this.paymentService = paymentService;
    }


    @GetMapping("/payments")
    @PreAuthorize("hasAnyRole('Admin','SuperEngineer')")
    public ResponseEntity<List<PaymentResponse>> getPayments(
            @RequestParam(required = false) Integer month,
            @RequestParam(required = false) Integer year) {

        // Default to PREVIOUS month if not provided
        if (month == null || year == null) {
            LocalDate previousMonth = LocalDate.now().minusMonths(1);
            month = previousMonth.getMonthValue();
            year  = previousMonth.getYear();
        }

        return ResponseEntity.ok(paymentService.getPaymentsByMonthAndYear(month, year));
    }


    @PatchMapping("/payment/{paymentId}")
    @PreAuthorize("hasAnyRole('Admin','SuperEngineer')")
    public ResponseEntity<PaymentResponse> editPayment(@PathVariable Long paymentId,
                                                       @RequestBody EditPaymentRequest request,
                                                       @RequestParam String editedBy){
        return ResponseEntity.ok(paymentService.editPayment(paymentId,request,editedBy));
    }


    @PatchMapping("/payment/{paymentId}/paid")
    @PreAuthorize("hasAnyRole('Admin','SuperEngineer')")
    public ResponseEntity<PaymentResponse> paidSalary(@PathVariable Long paymentId,
                                                      @RequestParam String paidBy){
        return ResponseEntity.ok(paymentService.markAsPaid(paymentId,paidBy));
    }


    /**
     * POST /api/engineer/{engineerId}/payment/generate?paymentMonth=2025-03-01
     * Calculates and generates the monthly payment transaction based on attendance.
     */
//    @PostMapping("/{engineerId}/payment/generate")
//    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer')")
//    public ResponseEntity<EngineerPaymentResponse> generatePayment(
//            @PathVariable Long engineerId,
//            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate paymentMonth) {
//        return ResponseEntity.ok(paymentService.generateOrGetPayment(engineerId, paymentMonth));
//    }
//
//    /**
//     * POST /api/engineer/payment/record
//     * Records a full or partial payment against an existing transaction.
//     */
//    @PostMapping("/payment/record")
//    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer')")
//    public ResponseEntity<EngineerPaymentResponse> recordPayment(
//            @RequestBody EngineerPaymentRequest request) {
//        return ResponseEntity.ok(paymentService.recordPayment(request));
//    }
//
//    /**
//     * GET /api/engineer/{engineerId}/payment/history
//     * Returns all payment transactions for a specific engineer.
//     */
//    @GetMapping("/{engineerId}/payment/history")
//    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer')")
//    public ResponseEntity<List<EngineerPaymentResponse>> getPaymentHistory(
//            @PathVariable Long engineerId) {
//        return ResponseEntity.ok(paymentService.getPaymentHistoryByEngineer(engineerId));
//    }
//
//    /**
//     * GET /api/engineer/payment/month?paymentMonth=2025-03-01
//     * Returns all engineer payment transactions for a given month.
//     */
//    @GetMapping("/payment/month")
//    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer')")
//    public ResponseEntity<List<EngineerPaymentResponse>> getPaymentsByMonth(
//            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate paymentMonth) {
//        return ResponseEntity.ok(paymentService.getAllPaymentsByMonth(paymentMonth));
//    }
//
//    /**
//     * GET /api/engineer/payment/{paymentId}
//     * Returns a specific payment transaction.
//     */
//    @GetMapping("/payment/{paymentId}")
//    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer')")
//    public ResponseEntity<EngineerPaymentResponse> getPaymentById(@PathVariable Long paymentId) {
//        return ResponseEntity.ok(paymentService.getPaymentById(paymentId));
//    }
//
//    /**
//     * POST /api/engineer/payment/bulk-generate?paymentMonth=2026-01-01
//     *
//     * Generates monthly payment for ALL active engineers in one call.
//     * - Engineers who left the org before this month are excluded.
//     * - Engineers who left mid-month are included with partial days.
//     * - Already-generated transactions are returned as-is (idempotent).
//     */
//    @PostMapping("/payment/bulk-generate")
//    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer')")
//    public ResponseEntity<BulkMonthlyPaymentResponse> generateBulkMonthlyPayment(
//            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate paymentMonth) {
//        return ResponseEntity.ok(paymentService.generateBulkMonthlyPayment(paymentMonth));
//    }
}