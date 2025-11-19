package com.nagpurproperty.NagpurProperty.DTO.LandDto;

import com.nagpurproperty.NagpurProperty.DTO.AddressDto.AddressRequestDto;
import com.nagpurproperty.NagpurProperty.DTO.LandDto.LandTransactions.LandTransactionDto;
import com.nagpurproperty.NagpurProperty.DTO.OwnerDto.OwnerRequestDto;
import com.nagpurproperty.NagpurProperty.DTO.OwnerDto.OwnerResponseDto;
import com.nagpurproperty.NagpurProperty.DTO.PartnerDto.PartnerDto;
import com.nagpurproperty.NagpurProperty.DTO.PartnerDto.PartnerResponseDto;
import com.nagpurproperty.NagpurProperty.DTO.PurchaserDto.PurchaserRequestDto;
import com.nagpurproperty.NagpurProperty.DTO.PurchaserDto.PurchaserResponseDto;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.LandFor;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.LandType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.time.LocalDate;
import java.util.List;

public class LandResponseDto {
    private Long id;
    private Double area;
    private Double tokenAmount;
    private LocalDate tokenDate;
    private Double agreementAmount;
    private LocalDate agreementDate;
    private Double registryAmount;
    private LocalDate registryDate;
    private Double totalAmount;
//    private Double soldAmount;
    private Double reamingAmount;
    private LandType landType;
    private LandFor landFor;
    private AddressRequestDto address;
    private PurchaserResponseDto purchaser;
    private OwnerResponseDto owner;
    private List<PartnerResponseDto> partners;

//    private List<LandTransactionDto> landTransactions;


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


    public AddressRequestDto getAddress() {
        return address;
    }

    public void setAddress(AddressRequestDto address) {
        this.address = address;
    }

    public PurchaserResponseDto getPurchaser() {
        return purchaser;
    }

    public void setPurchaser(PurchaserResponseDto purchaser) {
        this.purchaser = purchaser;
    }

    public OwnerResponseDto getOwner() {
        return owner;
    }

    public void setOwner(OwnerResponseDto owner) {
        this.owner = owner;
    }

    public List<PartnerResponseDto> getPartners() {
        return partners;
    }

    public void setPartners(List<PartnerResponseDto> partners) {
        this.partners = partners;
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
}
