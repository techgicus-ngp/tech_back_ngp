package com.nagpurproperty.NagpurProperty.DTO.WorkerDto;

import java.util.List;

public class WorkerReportDTO {

    private Long workerId;
    private String workerName;
    private String siteName;

    private Double totalDaysWorked;
    private Double totalWageAmount;

    private Double totalPaidAmount;
    private Double balanceAmount;

    private List<AttendanceDTO> attendance;
    private List<PaymentDTO> payments;

    public Long getWorkerId() {
        return workerId;
    }

    public void setWorkerId(Long workerId) {
        this.workerId = workerId;
    }

    public String getWorkerName() {
        return workerName;
    }

    public void setWorkerName(String workerName) {
        this.workerName = workerName;
    }

    public String getSiteName() {
        return siteName;
    }

    public void setSiteName(String siteName) {
        this.siteName = siteName;
    }

    public Double getTotalDaysWorked() {
        return totalDaysWorked;
    }

    public void setTotalDaysWorked(Double totalDaysWorked) {
        this.totalDaysWorked = totalDaysWorked;
    }

    public Double getTotalWageAmount() {
        return totalWageAmount;
    }

    public void setTotalWageAmount(Double totalWageAmount) {
        this.totalWageAmount = totalWageAmount;
    }

    public Double getTotalPaidAmount() {
        return totalPaidAmount;
    }

    public void setTotalPaidAmount(Double totalPaidAmount) {
        this.totalPaidAmount = totalPaidAmount;
    }

    public Double getBalanceAmount() {
        return balanceAmount;
    }

    public void setBalanceAmount(Double balanceAmount) {
        this.balanceAmount = balanceAmount;
    }

    public List<AttendanceDTO> getAttendance() {
        return attendance;
    }

    public void setAttendance(List<AttendanceDTO> attendance) {
        this.attendance = attendance;
    }

    public List<PaymentDTO> getPayments() {
        return payments;
    }

    public void setPayments(List<PaymentDTO> payments) {
        this.payments = payments;
    }
}