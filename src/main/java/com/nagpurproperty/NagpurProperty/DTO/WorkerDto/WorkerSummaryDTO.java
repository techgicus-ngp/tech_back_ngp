package com.nagpurproperty.NagpurProperty.DTO.WorkerDto;

public class WorkerSummaryDTO {

    private String workerName;
    private Double daysWorked;
    private Double totalSalary;
    private Double totalPaid;
    private Double balance;


    public String getWorkerName() {
        return workerName;
    }

    public void setWorkerName(String workerName) {
        this.workerName = workerName;
    }

    public Double getDaysWorked() {
        return daysWorked;
    }

    public void setDaysWorked(Double daysWorked) {
        this.daysWorked = daysWorked;
    }

    public Double getTotalSalary() {
        return totalSalary;
    }

    public void setTotalSalary(Double totalSalary) {
        this.totalSalary = totalSalary;
    }

    public Double getTotalPaid() {
        return totalPaid;
    }

    public void setTotalPaid(Double totalPaid) {
        this.totalPaid = totalPaid;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }
}