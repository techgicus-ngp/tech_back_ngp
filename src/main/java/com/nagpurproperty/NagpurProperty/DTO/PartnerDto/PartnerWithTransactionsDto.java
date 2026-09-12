package com.nagpurproperty.NagpurProperty.DTO.PartnerDto;

import com.nagpurproperty.NagpurProperty.DTO.LandDto.LandTransactions.LandTransactionDto;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

public class PartnerWithTransactionsDto {
    private Long id;
    private String name;
    private String city;
    private String phoneNumber;
    private Double total;
    private List<LandTransactionDto> landTransactions;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PartnerWithTransactionsDto that = (PartnerWithTransactionsDto) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public List<LandTransactionDto> getLandTransactions() {
        return landTransactions;
    }

    public void setLandTransactions(List<LandTransactionDto> landTransactions) {
        this.landTransactions = landTransactions;
    }

    @Override
    public String toString() {
        return "PartnerWithTransactionsDto{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +

                ", landTransactions=" + landTransactions +
                '}';
    }

}
