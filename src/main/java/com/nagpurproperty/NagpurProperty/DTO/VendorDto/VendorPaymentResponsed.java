package com.nagpurproperty.NagpurProperty.DTO.VendorDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.InstallmentStatus;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.ProjectStatus;

import java.time.LocalDate;

public class VendorPaymentResponsed {
    private Long id;
    private Double amount;
    private InstallmentStatus paymentMode;
    private LocalDate paymentDate;
    private String remark;
    private ProjectSummary project;
    private VendorSummary vendor;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }


    public InstallmentStatus getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(InstallmentStatus paymentMode) {
        this.paymentMode = paymentMode;
    }

    public LocalDate getPaymentDate() { return paymentDate; }
    public void setPaymentDate(LocalDate paymentDate) { this.paymentDate = paymentDate; }

    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }

    public ProjectSummary getProject() { return project; }
    public void setProject(ProjectSummary project) { this.project = project; }

    public VendorSummary getVendor() { return vendor; }
    public void setVendor(VendorSummary vendor) { this.vendor = vendor; }

    // Inner DTOs
    public static class ProjectSummary {
        private Long id;
        private String name;
        private ProjectStatus status;
        private String location;

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public ProjectStatus getStatus() {
            return status;
        }

        public void setStatus(ProjectStatus status) {
            this.status = status;
        }

        public String getLocation() { return location; }
        public void setLocation(String location) { this.location = location; }
    }

    public static class VendorSummary {
        private Long id;
        private String vendorName;
        private String phoneNo;

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public String getVendorName() { return vendorName; }
        public void setVendorName(String vendorName) { this.vendorName = vendorName; }

        public String getPhoneNo() { return phoneNo; }
        public void setPhoneNo(String phoneNo) { this.phoneNo = phoneNo; }
    }
}
