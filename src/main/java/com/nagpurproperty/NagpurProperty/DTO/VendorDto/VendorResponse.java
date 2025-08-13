package com.nagpurproperty.NagpurProperty.DTO.VendorDto;

public class VendorResponse {
    private Long id;
    private String VendorName;
    private String phoneNo;
//    private Long projectId;
//    private String projectName;
//    private String projectLocation;
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public String getVendorName() {
        return VendorName;
    }

    public void setVendorName(String vendorName) {
        VendorName = vendorName;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

//    public Long getProjectId() {
//        return projectId;
//    }
//
//    public void setProjectId(Long projectId) {
//        this.projectId = projectId;
//    }
//
//    public String getProjectName() {
//        return projectName;
//    }
//
//    public void setProjectName(String projectName) {
//        this.projectName = projectName;
//    }
//
//    public String getProjectLocation() {
//        return projectLocation;
//    }
//
//    public void setProjectLocation(String projectLocation) {
//        this.projectLocation = projectLocation;
//    }
}
