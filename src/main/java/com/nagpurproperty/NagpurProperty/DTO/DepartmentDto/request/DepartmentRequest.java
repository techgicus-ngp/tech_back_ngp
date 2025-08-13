package com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.request;




public class DepartmentRequest {

    private String departmentName;

    public DepartmentRequest(String departmentName) {
        this.departmentName = departmentName;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }
}