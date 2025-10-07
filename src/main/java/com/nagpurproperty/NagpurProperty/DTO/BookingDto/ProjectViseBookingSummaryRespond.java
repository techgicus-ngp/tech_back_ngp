package com.nagpurproperty.NagpurProperty.DTO.BookingDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.BookingStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.time.LocalDate;

public class ProjectViseBookingSummaryRespond {

    private Long id;

    private String customerName;

    private String address;
    private String city;
    private String state;


    private Double plotno;
    private String khNo;
    private String mouza;
    private String phno;
    private String size;

    private String totalAmount;


    @Enumerated(EnumType.STRING)
    private BookingStatus bookingStatus = BookingStatus.BOOKED;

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

    public Double getPlotno() {
        return plotno;
    }

    public void setPlotno(Double plotno) {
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

    public String getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(String totalAmount) {
        this.totalAmount = totalAmount;
    }

    public BookingStatus getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(BookingStatus bookingStatus) {
        this.bookingStatus = bookingStatus;
    }
}
