package com.nagpurproperty.NagpurProperty.Entity;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import java.io.Serializable;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Entity
@Table(name = "person")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class
Person implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "phone_number")
    private String phoneNumber;

    @Column(name = "address")
    private String address;

    @Column(name = "aadhar_number")
    private String aadharNumber;

    @OneToOne( mappedBy = "owner")
    @JsonIgnoreProperties
    private Land ownedLand;

    @OneToOne( mappedBy = "purchaser")
    @JsonIgnoreProperties
    private Land purchasedLand;

    @OneToMany(mappedBy = "person", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties
    private List<LandTransaction> landTransactions;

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

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAadharNumber() {
        return aadharNumber;
    }

    public void setAadharNumber(String aadharNumber) {
        this.aadharNumber = aadharNumber;
    }

    public Land getOwnedLand() {
        return ownedLand;
    }

    public void setOwnedLand(Land ownedLand) {
        this.ownedLand = ownedLand;
    }

    public Land getPurchasedLand() {
        return purchasedLand;
    }

    public void setPurchasedLand(Land purchasedLand) {
        this.purchasedLand = purchasedLand;
    }

    public List<LandTransaction> getLandTransactions() {
        return landTransactions;
    }

    public void setLandTransactions(List<LandTransaction> landTransactions) {
        this.landTransactions = landTransactions;
    }

    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", address='" + address + '\'' +
                ", aadharNumber='" + aadharNumber + '\'' +
                ", ownedLand=" + ownedLand +
                ", purchasedLand=" + purchasedLand +
                ", landTransactions=" + landTransactions +
                '}';
    }
}