package com.nagpurproperty.NagpurProperty.DTO.MachineDto.MaintenanceDto;

public class MaintenanceStatusRequest {
    private String status;
    private String billimage;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getBillimage() {
        return billimage;
    }

    public void setBillimage(String billimage) {
        this.billimage = billimage;
    }
}
