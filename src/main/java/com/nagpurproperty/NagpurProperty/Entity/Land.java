package com.nagpurproperty.NagpurProperty.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.LandFor;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.LandType;
import jakarta.persistence.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "land")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Land implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "area")
    private Double area;

    @Column(name = "token_amount")
    private Double tokenAmount;
    @Column(name = "token_date")
    private LocalDate tokenDate;

    @Column(name = "agreement_amount")
    private Double agreementAmount;
    @Column(name = "agreement_date")
    private LocalDate agreementDate;
    @Column(name = "registry_amount")
    private Double registryAmount;

    @Column(name = "registry_date")
    private LocalDate registryDate;

    @Column(name = "total_amount")
    private Double totalAmount;

    @Column(name = "reaming_amount")
    private Double reamingAmount;

    @Enumerated(EnumType.STRING)
    private LandType landType;

    @Enumerated(EnumType.STRING)
    private LandFor landFor;

    @JsonIgnoreProperties(value = { "land" }, allowSetters = true)
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(unique = true)
    private Address address;

    @JsonIgnoreProperties(value = { "ownedLand", "purchasedLand" }, allowSetters = true)
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(unique = true)
    private Person owner;

    @JsonIgnoreProperties(value = { "ownedLand", "purchasedLand" }, allowSetters = true)
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(unique = true)
    private Person purchaser;

//    @OneToMany( mappedBy = "land",cascade = CascadeType.ALL, orphanRemoval = true)
//    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
//    @JsonIgnoreProperties(value = { "land" }, allowSetters = true)
//    private Set<Partner> partners = new HashSet<>();

//    @ManyToMany(cascade = CascadeType.ALL)
//    @JoinTable(
//            name = "land_partner",
//            joinColumns = @JoinColumn(name = "land_id"),
//            inverseJoinColumns = @JoinColumn(name = "partner_id")
//    )
//    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
//    @JsonIgnoreProperties(value = { "lands" }, allowSetters = true)
//    private Set<Partner> partners = new HashSet<>();

    @ManyToMany(cascade = { CascadeType.PERSIST, CascadeType.MERGE }) // ❌ remove REMOVE
    @JoinTable(
            name = "land_partner",
            joinColumns = @JoinColumn(name = "land_id"),
            inverseJoinColumns = @JoinColumn(name = "partner_id")
    )
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "lands" }, allowSetters = true)
    private Set<Partner> partners = new HashSet<>();
    @OneToMany(mappedBy = "land", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("land")
    private Set<LandTransaction> landTransactions = new HashSet<>();


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getArea() {
        return area;
    }

    public void setArea(Double area) {
        this.area = area;
    }

    public Double getTokenAmount() {
        return tokenAmount;
    }

    public void setTokenAmount(Double tokenAmount) {
        this.tokenAmount = tokenAmount;
    }

    public LocalDate getTokenDate() {
        return tokenDate;
    }

    public void setTokenDate(LocalDate tokenDate) {
        this.tokenDate = tokenDate;
    }

    public Double getAgreementAmount() {
        return agreementAmount;
    }

    public void setAgreementAmount(Double agreementAmount) {
        this.agreementAmount = agreementAmount;
    }

    public LocalDate getAgreementDate() {
        return agreementDate;
    }

    public void setAgreementDate(LocalDate agreementDate) {
        this.agreementDate = agreementDate;
    }

    public Double getRegistryAmount() {
        return registryAmount;
    }

    public void setRegistryAmount(Double registryAmount) {
        this.registryAmount = registryAmount;
    }

    public LocalDate getRegistryDate() {
        return registryDate;
    }

    public void setRegistryDate(LocalDate registryDate) {
        this.registryDate = registryDate;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Double getReamingAmount() {
        return reamingAmount;
    }

    public void setReamingAmount(Double reamingAmount) {
        this.reamingAmount = reamingAmount;
    }

    public LandType getLandType() {
        return landType;
    }

    public void setLandType(LandType landType) {
        this.landType = landType;
    }

    public LandFor getLandFor() {
        return landFor;
    }

    public void setLandFor(LandFor landFor) {
        this.landFor = landFor;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public Person getOwner() {
        return owner;
    }

    public void setOwner(Person owner) {
        this.owner = owner;
    }

    public Person getPurchaser() {
        return purchaser;
    }

    public void setPurchaser(Person purchaser) {
        this.purchaser = purchaser;
    }

    public Set<Partner> getPartners() {
        return partners;
    }

    public void setPartners(Set<Partner> partners) {
        this.partners = partners;
    }

    public Set<LandTransaction> getLandTransactions() {
        return landTransactions;
    }

    public void setLandTransactions(Set<LandTransaction> landTransactions) {
        this.landTransactions = landTransactions;
    }

    @Override
    public String toString() {
        return "Land{" +
                "id=" + id +
                ", area=" + area +
                ", tokenAmount=" + tokenAmount +
                ", tokenDate=" + tokenDate +
                ", agreementAmount=" + agreementAmount +
                ", agreementDate=" + agreementDate +
                ", registryAmount=" + registryAmount +
                ", registryDate=" + registryDate +
                ", totalAmount=" + totalAmount +
                ", reamingAmount=" + reamingAmount +
                ", address=" + address +
                ", owner=" + owner +
                ", purchaser=" + purchaser +
                ", partners=" + partners +
                '}';
    }
}