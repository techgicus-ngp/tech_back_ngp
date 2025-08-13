package com.nagpurproperty.NagpurProperty.Entity;


import com.fasterxml.jackson.annotation.JsonBackReference;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.BookingStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private String dob;
    private String age;
    private String anniversary;
    private String address;
    private String city;
    private String state;
    private String pincode;
    private String occupation;
    private String contactNo;
    private String email;
    private String nominee;
    private String nomineeAge;
    private String relation;
    private String plotno;
    private String khNo;
    private String mouza;
    private String phno;
    private String size;
    private String sqmtr;
    private String sqft;
    private String projectName;
    private String rate;
    private String totalAmount;

    private LocalDate tokenDate;
    private LocalDate dpDate;
    private String dpAmount;
    private LocalDate installmentDate;
    private String installmentAmount;
    private String noOfInstallment;
    private String anySpecialConduction;
    @Enumerated(EnumType.STRING)
    private BookingStatus bookingStatus = BookingStatus.BOOKED;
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

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getAnniversary() {
        return anniversary;
    }

    public void setAnniversary(String anniversary) {
        this.anniversary = anniversary;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public String getOccupation() {
        return occupation;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    public String getContactNo() {
        return contactNo;
    }

    public void setContactNo(String contactNo) {
        this.contactNo = contactNo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNominee() {
        return nominee;
    }

    public void setNominee(String nominee) {
        this.nominee = nominee;
    }

    public String getNomineeAge() {
        return nomineeAge;
    }

    public void setNomineeAge(String nomineeAge) {
        this.nomineeAge = nomineeAge;
    }

    public String getRelation() {
        return relation;
    }

    public void setRelation(String relation) {
        this.relation = relation;
    }

    public String getPlotno() {
        return plotno;
    }

    public void setPlotno(String plotno) {
        this.plotno = plotno;
    }

    public String getKhNo() {
        return khNo;
    }

    public void setKhNo(String khNo) {
        this.khNo = khNo;
    }

    public String getMouza() {
        return mouza;
    }

    public void setMouza(String mouza) {
        this.mouza = mouza;
    }

    public String getPhno() {
        return phno;
    }

    public void setPhno(String phno) {
        this.phno = phno;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getSqmtr() {
        return sqmtr;
    }

    public void setSqmtr(String sqmtr) {
        this.sqmtr = sqmtr;
    }

    public String getSqft() {
        return sqft;
    }

    public void setSqft(String sqft) {
        this.sqft = sqft;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getRate() {
        return rate;
    }

    public void setRate(String rate) {
        this.rate = rate;
    }

    public String getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(String totalAmount) {
        this.totalAmount = totalAmount;
    }

    public LocalDate getTokenDate() {
        return tokenDate;
    }

    public void setTokenDate(LocalDate tokenDate) {
        this.tokenDate = tokenDate;
    }

    public LocalDate getDpDate() {
        return dpDate;
    }

    public void setDpDate(LocalDate dpDate) {
        this.dpDate = dpDate;
    }

    public String getDpAmount() {
        return dpAmount;
    }

    public void setDpAmount(String dpAmount) {
        this.dpAmount = dpAmount;
    }

    public LocalDate getInstallmentDate() {
        return installmentDate;
    }

    public void setInstallmentDate(LocalDate installmentDate) {
        this.installmentDate = installmentDate;
    }

    public String getInstallmentAmount() {
        return installmentAmount;
    }

    public void setInstallmentAmount(String installmentAmount) {
        this.installmentAmount = installmentAmount;
    }

    public String getNoOfInstallment() {
        return noOfInstallment;
    }

    public void setNoOfInstallment(String noOfInstallment) {
        this.noOfInstallment = noOfInstallment;
    }

    public String getAnySpecialConduction() {
        return anySpecialConduction;
    }

    public void setAnySpecialConduction(String anySpecialConduction) {
        this.anySpecialConduction = anySpecialConduction;
    }

    public BookingStatus getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(BookingStatus bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    public Layout getLayout() {
        return layout;
    }

    public void setLayout(Layout layout) {
        this.layout = layout;
    }
}
