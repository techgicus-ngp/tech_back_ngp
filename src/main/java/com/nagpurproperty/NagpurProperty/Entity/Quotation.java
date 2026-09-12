package com.nagpurproperty.NagpurProperty.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Quotation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;
    private String coustomerName;
    private String projectName;
    private String mouza;
    private String plotno;
    private String area;
    private String rate;
    private String totalCost;
    private String bookingAmount;
    private String balanceAmount;
    private String downPayment;
    private String remainingAmount;
    private String noOfEMI;
    private String monthlyEMI;
    private String bankFinance;
    private String stampDuty;
    private String registrationFess;
    private String anyspecialConduction;
    private String bPname;
    private String directorsign;

    @ManyToOne
    @JoinColumn(name = "layout_id")
    @JsonBackReference
    private Layout layout;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getCoustomerName() {
        return coustomerName;
    }

    public void setCoustomerName(String coustomerName) {
        this.coustomerName = coustomerName;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getMouza() {
        return mouza;
    }

    public void setMouza(String mouza) {
        this.mouza = mouza;
    }

    public String getPlotno() {
        return plotno;
    }

    public void setPlotno(String plotno) {
        this.plotno = plotno;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getRate() {
        return rate;
    }

    public void setRate(String rate) {
        this.rate = rate;
    }

    public String getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(String totalCost) {
        this.totalCost = totalCost;
    }

    public String getBookingAmount() {
        return bookingAmount;
    }

    public void setBookingAmount(String bookingAmount) {
        this.bookingAmount = bookingAmount;
    }

    public String getBalanceAmount() {
        return balanceAmount;
    }

    public void setBalanceAmount(String balanceAmount) {
        this.balanceAmount = balanceAmount;
    }

    public String getDownPayment() {
        return downPayment;
    }

    public void setDownPayment(String downPayment) {
        this.downPayment = downPayment;
    }

    public String getRemainingAmount() {
        return remainingAmount;
    }

    public void setRemainingAmount(String remainingAmount) {
        this.remainingAmount = remainingAmount;
    }

    public String getNoOfEMI() {
        return noOfEMI;
    }

    public void setNoOfEMI(String noOfEMI) {
        this.noOfEMI = noOfEMI;
    }

    public String getMonthlyEMI() {
        return monthlyEMI;
    }

    public void setMonthlyEMI(String monthlyEMI) {
        this.monthlyEMI = monthlyEMI;
    }

    public String getBankFinance() {
        return bankFinance;
    }

    public void setBankFinance(String bankFinance) {
        this.bankFinance = bankFinance;
    }

    public String getStampDuty() {
        return stampDuty;
    }

    public void setStampDuty(String stampDuty) {
        this.stampDuty = stampDuty;
    }

    public String getRegistrationFess() {
        return registrationFess;
    }

    public void setRegistrationFess(String registrationFess) {
        this.registrationFess = registrationFess;
    }

    public String getAnyspecialConduction() {
        return anyspecialConduction;
    }

    public void setAnyspecialConduction(String anyspecialConduction) {
        this.anyspecialConduction = anyspecialConduction;
    }

    public String getbPname() {
        return bPname;
    }

    public void setbPname(String bPname) {
        this.bPname = bPname;
    }

    public String getDirectorsign() {
        return directorsign;
    }

    public void setDirectorsign(String directorsign) {
        this.directorsign = directorsign;
    }

    public Layout getLayout() {
        return layout;
    }

    public void setLayout(Layout layout) {
        this.layout = layout;
    }
}
