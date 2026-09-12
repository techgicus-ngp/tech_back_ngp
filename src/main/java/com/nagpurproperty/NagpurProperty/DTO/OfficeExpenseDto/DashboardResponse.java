package com.nagpurproperty.NagpurProperty.DTO.OfficeExpenseDto;

import java.util.List;

public class DashboardResponse {
    private Double totalAmount;
    private Double usedAmount;
    private Double balanceAmount;
    private List<AmountReceivedDTO> amountReceived;
    private List<OfficeExpensesDTO> officeExpenses;

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Double getUsedAmount() {
        return usedAmount;
    }

    public void setUsedAmount(Double usedAmount) {
        this.usedAmount = usedAmount;
    }

    public Double getBalanceAmount() {
        return balanceAmount;
    }

    public void setBalanceAmount(Double balanceAmount) {
        this.balanceAmount = balanceAmount;
    }

    public List<AmountReceivedDTO> getAmountReceived() {
        return amountReceived;
    }

    public void setAmountReceived(List<AmountReceivedDTO> amountReceived) {
        this.amountReceived = amountReceived;
    }

    public List<OfficeExpensesDTO> getOfficeExpenses() {
        return officeExpenses;
    }

    public void setOfficeExpenses(List<OfficeExpensesDTO> officeExpenses) {
        this.officeExpenses = officeExpenses;
    }
}