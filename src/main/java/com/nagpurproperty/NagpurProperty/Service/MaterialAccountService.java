package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.VendorDto.VendorPaymentRequest;
import com.nagpurproperty.NagpurProperty.DTO.VendorDto.VendorPaymentResponsed;
import com.nagpurproperty.NagpurProperty.Entity.Vendor;
import com.nagpurproperty.NagpurProperty.Entity.VendorPayment;
import com.nagpurproperty.NagpurProperty.Repository.MaterialAccountRepository;
import com.nagpurproperty.NagpurProperty.Repository.MaterialPaymentRepository;
import com.nagpurproperty.NagpurProperty.Repository.VendorPaymentRepository;
import com.nagpurproperty.NagpurProperty.Repository.VendorRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class MaterialAccountService {

    @Autowired
    private MaterialAccountRepository accountRepository;

    @Autowired
    private MaterialPaymentRepository paymentRepository;



   @Autowired
    private VendorRepository vendorRepository;
    @Autowired
    private VendorPaymentRepository vendorPaymentRepository;

    @Transactional
    public VendorPaymentResponsed addVendorPayment(VendorPaymentRequest request) {

        Vendor vendor = vendorRepository.findById(request.getVendorId())
                .orElseThrow(() -> new EntityNotFoundException("Vendor not found"));

        double paymentAmount = request.getAmount() == null ? 0.0 : request.getAmount();

        double totalAmount = vendor.getTotalAmount() == null ? 0.0 : vendor.getTotalAmount();
        double paidAmount  = vendor.getPaidAmount() == null ? 0.0 : vendor.getPaidAmount();

        double newPaidAmount = paidAmount + paymentAmount;
        double newBalance    = totalAmount - newPaidAmount;

        if (newBalance < 0) {
            throw new IllegalArgumentException("Payment exceeds vendor balance");
        }

        VendorPayment payment = new VendorPayment();
        payment.setAmount(paymentAmount);
        payment.setPaymentMode(request.getPaymentMode());
        payment.setRemark(request.getRemark());
        payment.setPaymentDate(LocalDate.now());
        payment.setVendor(vendor);
        payment.setSiteName(request.getSiteName());

        vendor.setPaidAmount(newPaidAmount);
        vendor.setBalanceAmount(newBalance);

        vendorPaymentRepository.save(payment);
        vendorRepository.save(vendor);

        VendorPaymentResponsed response = new VendorPaymentResponsed();
       // response.setPaymentId(payment.getId());
        response.setVendorId(vendor.getId());
        //response.setVendorName(vendor.getVendorName());
        response.setPaidAmount(newPaidAmount);
        response.setTotalAmount(totalAmount);
        response.setBalanceAmount(newBalance);
        //response.set("Vendor payment added successfully");
        response.setSiteName(payment.getSiteName());

        return response;
    }

    /* ---------------- GET ALL ---------------- */
    public List<VendorPaymentResponsed> getAllPayments() {
        return vendorPaymentRepository.findAll()
                .stream().map(this::mapToDto).toList();
    }

    /* ---------------- GET BY ID ---------------- */
    public VendorPaymentResponsed getPaymentById(Long id) {
        VendorPayment payment = vendorPaymentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Payment not found"));
        return mapToDto(payment);
    }

    /* ---------------- GET BY VENDOR ID ---------------- */
    public List<VendorPaymentResponsed> getPaymentsByVendor(Long vendorId) {
        return vendorPaymentRepository.findByVendorId(vendorId)
                .stream().map(this::mapToDto).toList();
    }

    /* ---------------- UPDATE PAYMENT ---------------- */
    @Transactional
    public VendorPaymentResponsed updatePayment(Long paymentId, VendorPaymentRequest request) {

        VendorPayment payment = vendorPaymentRepository.findById(paymentId)
                .orElseThrow(() -> new EntityNotFoundException("Payment not found"));

        Vendor vendor = payment.getVendor();

        double oldAmount = payment.getAmount();
        double newAmount = request.getAmount();

        double paid = vendor.getPaidAmount() == null ? 0.0 : vendor.getPaidAmount();
        double total = vendor.getTotalAmount() == null ? 0.0 : vendor.getTotalAmount();

        double recalculatedPaid = paid - oldAmount + newAmount;
        double recalculatedBalance = total - recalculatedPaid;

        if (recalculatedBalance < 0) {
            throw new IllegalArgumentException("Payment exceeds vendor balance");
        }

        payment.setAmount(newAmount);
        payment.setPaymentMode(request.getPaymentMode());
        payment.setRemark(request.getRemark());
        payment.setPaymentDate(LocalDate.now());

        vendor.setPaidAmount(recalculatedPaid);
        vendor.setBalanceAmount(recalculatedBalance);
        vendorPaymentRepository.save(payment); // 🔥 IMPORTANT

        return mapToDto(payment);
    }

    /* ---------------- DELETE PAYMENT ---------------- */
    public void deletePayment(Long paymentId) {

        VendorPayment payment = vendorPaymentRepository.findById(paymentId)
                .orElseThrow(() -> new EntityNotFoundException("Payment not found"));

        Vendor vendor = payment.getVendor();

        double paid = vendor.getPaidAmount() == null ? 0.0 : vendor.getPaidAmount();
        double total = vendor.getTotalAmount() == null ? 0.0 : vendor.getTotalAmount();

        vendor.setPaidAmount(paid - payment.getAmount());
        vendor.setBalanceAmount(total - vendor.getPaidAmount());

        vendorPaymentRepository.delete(payment);
    }

    @Transactional(readOnly = true)
    public List<VendorPaymentResponsed> getPaymentsBySite(String siteName) {

        List<VendorPayment> payments =
                vendorPaymentRepository.findBySiteNameOrderByPaymentDateDesc(siteName);

       // double totalPaid = payments.stream()
       //         .mapToDouble(p -> p.getAmount() == null ? 0.0 : p.getAmount()).sum();

        return payments.stream()
                .map(this::mapToDto)
                .toList();
    }


    @Transactional(readOnly = true)
    public List<VendorPaymentResponsed> getPaymentsByVendorAndSite(
            Long vendorId, String siteName) {

        vendorRepository.findById(vendorId)
                .orElseThrow(() -> new EntityNotFoundException("Vendor not found: " + vendorId));

        List<VendorPayment> payments =
                vendorPaymentRepository
                        .findByVendorIdAndSiteNameOrderByPaymentDateDesc(vendorId, siteName);

        return payments.stream()
                .map(this::mapToDto)
                .toList();
    }



    /* ---------------- MAPPER ---------------- */
    private VendorPaymentResponsed mapToDto(VendorPayment p) {

        Vendor v = p.getVendor();

        VendorPaymentResponsed dto = new VendorPaymentResponsed();
        dto.setPaymentId(p.getId());
        dto.setVendorId(v.getId());
        dto.setVendorName(v.getVendorName());
        dto.setAmount(p.getAmount());
        dto.setPaymentMode(p.getPaymentMode());
        dto.setRemark(p.getRemark());
        dto.setPaymentDate(p.getPaymentDate());

        dto.setTotalAmount(v.getTotalAmount());
        dto.setPaidAmount(v.getPaidAmount());
        dto.setBalanceAmount(v.getBalanceAmount());
        dto.setSiteName(p.getSiteName());

        return dto;
    }
}
