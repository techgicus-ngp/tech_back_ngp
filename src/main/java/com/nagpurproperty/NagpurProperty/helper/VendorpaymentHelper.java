//package com.nagpurproperty.NagpurProperty.helper;
//
//import com.nagpurproperty.NagpurProperty.DTO.VendorDto.VendorPaymentResponsed;
//import com.nagpurproperty.NagpurProperty.Entity.VendorPayment;
//import org.springframework.stereotype.Component;
//
//@Component
//public class VendorpaymentHelper {
//    public VendorPaymentResponsed mapToResponse(VendorPayment vendorPayment) {
//        VendorPaymentResponsed response = new VendorPaymentResponsed();
//        response.setId(vendorPayment.getId());
//        response.setAmount(vendorPayment.getAmount());
//        response.setPaymentMode(vendorPayment.getPaymentMode());
//        response.setPaymentDate(vendorPayment.getPaymentDate());
//        response.setRemark(vendorPayment.getRemark());
//
//        // Project summary
//        VendorPaymentResponsed.ProjectSummary projectSummary = new VendorPaymentResponsed.ProjectSummary();
//        if (vendorPayment.getProject() != null) {
//            projectSummary.setId(vendorPayment.getProject().getId());
//            projectSummary.setName(vendorPayment.getProject().getName());
//            projectSummary.setStatus(vendorPayment.getProject().getStatus());
//            projectSummary.setLocation(vendorPayment.getProject().getLocation());
//        }
//        response.setProject(projectSummary);
//
//        // Vendor summary
//        VendorPaymentResponsed.VendorSummary vendorSummary = new VendorPaymentResponsed.VendorSummary();
//        if (vendorPayment.getVendor() != null) {
//            vendorSummary.setId(vendorPayment.getVendor().getId());
//            vendorSummary.setVendorName(vendorPayment.getVendor().getVendorName());
//            vendorSummary.setPhoneNo(vendorPayment.getVendor().getPhoneNo());
//        }
//        response.setVendor(vendorSummary);
//
//        return response;
//    }
//
//}
