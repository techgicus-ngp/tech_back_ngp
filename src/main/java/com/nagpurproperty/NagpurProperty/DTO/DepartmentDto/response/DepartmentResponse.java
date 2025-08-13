package com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response;



public class DepartmentResponse {

    private Long departmentId;

    private String departmentName;
    public DepartmentResponse(){}
    public DepartmentResponse(Long departmentId, String departmentName) {
        this.departmentId = departmentId;
        this.departmentName = departmentName;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }
}