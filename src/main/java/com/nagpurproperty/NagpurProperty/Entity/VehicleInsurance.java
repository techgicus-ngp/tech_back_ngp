package com.nagpurproperty.NagpurProperty.Entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class VehicleInsurance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String mechineName;
    private String insuranceCompanyName;
    private Double amount;
    private LocalDate startDate;
    private LocalDate endDate;
    private String insuranceType;
    private String images;
    private String rcimage;
    private String driverlicenceimage;
    private String forwhom;
    private String IDBvalue;

    @ManyToOne
    @JoinColumn(name = "machine_id")
    private AddMachine machine;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMechineName() {
        return mechineName;
    }

    public void setMechineName(String mechineName) {
        this.mechineName = mechineName;
    }

    public String getInsuranceCompanyName() {
        return insuranceCompanyName;
    }

    public void setInsuranceCompanyName(String insuranceCompanyName) {
        this.insuranceCompanyName = insuranceCompanyName;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getInsuranceType() {
        return insuranceType;
    }

    public void setInsuranceType(String insuranceType) {
        this.insuranceType = insuranceType;
    }

    public String getImages() {
        return images;
    }

    public void setImages(String images) {
        this.images = images;
    }

    public String getForwhom() {
        return forwhom;
    }

    public void setForwhom(String forwhom) {
        this.forwhom = forwhom;
    }

    public String getRcimage() {
        return rcimage;
    }

    public void setRcimage(String rcimage) {
        this.rcimage = rcimage;
    }

    public String getDriverlicenceimage() {
        return driverlicenceimage;
    }

    public void setDriverlicenceimage(String driverlicenceimage) {
        this.driverlicenceimage = driverlicenceimage;
    }

    public AddMachine getMachine() {
        return machine;
    }

    public void setMachine(AddMachine machine) {
        this.machine = machine;
    }


    public String getIDBvalue() {
        return IDBvalue;
    }

    public void setIDBvalue(String IDBvalue) {
        this.IDBvalue = IDBvalue;
    }
}
