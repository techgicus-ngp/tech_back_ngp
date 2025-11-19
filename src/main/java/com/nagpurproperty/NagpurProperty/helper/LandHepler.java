//package com.nagpurproperty.NagpurProperty.helper;
//
//import com.nagpurproperty.NagpurProperty.DTO.AddressDto.AddressRequestDto;
//import com.nagpurproperty.NagpurProperty.DTO.LandDto.LandResponseDto;
//import com.nagpurproperty.NagpurProperty.DTO.LandDto.LandTransactions.LandTransactionDto;
//import com.nagpurproperty.NagpurProperty.DTO.OwnerDto.OwnerRequestDto;
//import com.nagpurproperty.NagpurProperty.DTO.OwnerDto.OwnerResponseDto;
//import com.nagpurproperty.NagpurProperty.DTO.PartnerDto.PartnerDto;
//import com.nagpurproperty.NagpurProperty.DTO.PartnerDto.PartnerResponseDto;
//import com.nagpurproperty.NagpurProperty.DTO.PurchaserDto.PurchaserRequestDto;
//import com.nagpurproperty.NagpurProperty.DTO.PurchaserDto.PurchaserResponseDto;
//import com.nagpurproperty.NagpurProperty.Entity.*;
//import org.hibernate.annotations.Comment;
//import org.springframework.stereotype.Component;
//
//import java.util.List;
//import java.util.stream.Collectors;
//
//@Component
//public class LandHepler {
//
//    public LandResponseDto convertToDto(Land land) {
//        LandResponseDto dto = new LandResponseDto();
//        dto.setId(land.getId());
//        dto.setArea(land.getArea());
//        dto.setTokenAmount(land.getTokenAmount());
//        dto.setTokenDate(land.getTokenDate());
//        dto.setAgreementAmount(land.getAgreementAmount());
//        dto.setAgreementDate(land.getAgreementDate());
//        dto.setRegistryAmount(land.getRegistryAmount());
//        dto.setRegistryDate(land.getRegistryDate());
//        dto.setTotalAmount(land.getTotalAmount());
//        dto.setReamingAmount(land.getReamingAmount());
//
//        // Nested DTOs
//        dto.setAddress(convertToAddressDto(land.getAddress()));
//        dto.setPurchaser(convertToPurchaserDto(land.getPurchaser()));
//        dto.setOwner(convertToOwnerDto(land.getOwner()));
//
//        if (land.getPartners() != null) {
//            List<PartnerResponseDto> partnerDtos = land.getPartners().stream()
//                    .map(this::convertToPartnerDto)
//                    .collect(Collectors.toList());
//            dto.setPartners(partnerDtos);
//        }
//
//        if (land.getLandTransactions() != null) {
//            List<LandTransactionDto> landTransactions = land.getLandTransactions().stream()
//                    .map(this::convertToTransactionDto)
//                    .collect(Collectors.toList());
//            dto.setLandTransactions(landTransactions);
//        }
//
//
//        return dto;
//    }
//
//    private AddressRequestDto convertToAddressDto(Address address) {
//        if (address == null) return null;
//
//        AddressRequestDto dto = new AddressRequestDto();
//        dto.setId(address.getId());
//        dto.setLandmark(address.getLandmark());
//        dto.setPincode(address.getPincode());
//        dto.setCity(address.getCity());
//        dto.setState(address.getState());
//        dto.setCountry(address.getCountry());
//        dto.setMuza(address.getMuza());
//        dto.setKhno(address.getKhno());
//        dto.setPhno(address.getPhno());
//        dto.setPlotno(address.getPlotno());
//        return dto;
//    }
//
//    private OwnerResponseDto convertToOwnerDto(Person person) {
//        if (person == null) return null;
//
//        OwnerResponseDto dto = new OwnerResponseDto();
//        dto.setId(person.getId());
//        dto.setName(person.getName());
//        dto.setPhoneNumber(person.getPhoneNumber());
//        dto.setAddress(person.getAddress());
//        dto.setAadharNumber(person.getAadharNumber());
//        List<LandTransactionDto> transactionDtos = person.getLandTransactions().stream()
//                .map(this::convertToTransactionDto)
//                .collect(Collectors.toList());
//        dto.setLandTransactions(transactionDtos);
//        return dto;
//
//    }
//
//    private PurchaserResponseDto convertToPurchaserDto(Person person) {
//        if (person == null) return null;
//
//        PurchaserResponseDto dto = new PurchaserResponseDto();
//        dto.setId(person.getId());
//        dto.setName(person.getName());
//        dto.setPhoneNumber(person.getPhoneNumber());
//        dto.setAddress(person.getAddress());
//        dto.setAadharNumber(person.getAadharNumber());
//        List<LandTransactionDto> transactionDtos = person.getLandTransactions().stream()
//                .map(this::convertToTransactionDto)
//                .collect(Collectors.toList());
//        dto.setLandTransactions(transactionDtos);
//        return dto;
//    }
//    private LandTransactionDto convertToTransactionDto(LandTransaction transaction) {
//        LandTransactionDto dto = new LandTransactionDto();
//        dto.setId(transaction.getId());
//        dto.setTransactionAmount(transaction.getTransactionAmount());
//        dto.setTransactionDate(transaction.getTransactionDate());
//        dto.setNote(transaction.getNote());
//        dto.setChange(transaction.getChange());
//        dto.setMadeBy(transaction.getMadeBy());
//        dto.setStatus(transaction.getStatus());
//        return dto;
//    }
//
//    private PartnerResponseDto convertToPartnerDto(Partner partner) {
//        if (partner == null) return null;
//
//        PartnerResponseDto dto = new PartnerResponseDto();
//        dto.setId(partner.getId());
//        dto.setName(partner.getName());
//        dto.setCity(partner.getCity());
//        dto.setPhoneNumber(partner.getPhoneNumber());
//        dto.setAddharNumber(partner.getAddhar_number());
//        dto.setEmail(partner.getEmail());
//        List<LandTransactionDto> transactionDtos = partner.getLandTransactions().stream()
//                .filter(tx -> tx.getLand() != null && tx.getLand().getId().equals(tx.getId()))
//                .map(this::convertToTransactionDto)
//                .collect(Collectors.toList());
//
//        dto.setLandTransactions(transactionDtos);
//
//        return dto;
//    }
//}
package com.nagpurproperty.NagpurProperty.helper;

import com.nagpurproperty.NagpurProperty.DTO.AddressDto.AddressRequestDto;
import com.nagpurproperty.NagpurProperty.DTO.LandDto.LandResponseDto;
import com.nagpurproperty.NagpurProperty.DTO.LandDto.LandTransactions.LandTransactionDto;
import com.nagpurproperty.NagpurProperty.DTO.OwnerDto.OwnerResponseDto;
import com.nagpurproperty.NagpurProperty.DTO.PartnerDto.PartnerResponseDto;
import com.nagpurproperty.NagpurProperty.DTO.PurchaserDto.PurchaserResponseDto;
import com.nagpurproperty.NagpurProperty.Entity.*;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class LandHepler {

    public LandResponseDto convertToDto(Land land) {
        LandResponseDto dto = new LandResponseDto();
        dto.setId(land.getId());
        dto.setArea(land.getArea());
        dto.setTokenAmount(land.getTokenAmount());
        dto.setTokenDate(land.getTokenDate());
        dto.setAgreementAmount(land.getAgreementAmount());
        dto.setAgreementDate(land.getAgreementDate());
        dto.setRegistryAmount(land.getRegistryAmount());
        dto.setRegistryDate(land.getRegistryDate());
        dto.setTotalAmount(land.getTotalAmount());
        dto.setReamingAmount(land.getReamingAmount());
        dto.setLandType(land.getLandType());
        dto.setLandFor(land.getLandFor());

        dto.setAddress(convertToAddressDto(land.getAddress()));
        dto.setPurchaser(convertToPurchaserDto(land.getPurchaser()));
        dto.setOwner(convertToOwnerDto(land.getOwner()));

        if (land.getPartners() != null) {
            Long landId = land.getId();
            List<PartnerResponseDto> partnerDtos = land.getPartners().stream()
                    .map(partner -> convertToPartnerDto(partner, landId))
                    .collect(Collectors.toList());
            dto.setPartners(partnerDtos);
        }

//        if (land.getLandTransactions() != null) {
//            List<LandTransactionDto> landTransactions = land.getLandTransactions().stream()
//                    .map(this::convertToTransactionDto)
//                    .collect(Collectors.toList());
//            dto.setLandTransactions(landTransactions);
//        }

        return dto;
    }

    private AddressRequestDto convertToAddressDto(Address address) {
        if (address == null) return null;

        AddressRequestDto dto = new AddressRequestDto();
        dto.setId(address.getId());
        dto.setLandmark(address.getLandmark());
        dto.setPincode(address.getPincode());
        dto.setCity(address.getCity());
        dto.setState(address.getState());
        dto.setCountry(address.getCountry());
        dto.setMuza(address.getMuza());
        dto.setKhno(address.getKhno());
        dto.setPhno(address.getPhno());
        dto.setPlotno(address.getPlotno());
        return dto;
    }

    private OwnerResponseDto convertToOwnerDto(Person person) {
        if (person == null) return null;

        OwnerResponseDto dto = new OwnerResponseDto();
        dto.setId(person.getId());
        dto.setName(person.getName());
        dto.setPhoneNumber(person.getPhoneNumber());
        dto.setAddress(person.getAddress());
        dto.setAadharNumber(person.getAadharNumber());

        List<LandTransactionDto> transactionDtos = person.getLandTransactions().stream()
                .map(this::convertToTransactionDto)
                .collect(Collectors.toList());
        dto.setLandTransactions(transactionDtos);

        return dto;
    }

    private PurchaserResponseDto convertToPurchaserDto(Person person) {
        if (person == null) return null;

        PurchaserResponseDto dto = new PurchaserResponseDto();
        dto.setId(person.getId());
        dto.setName(person.getName());
        dto.setPhoneNumber(person.getPhoneNumber());
        dto.setAddress(person.getAddress());
        dto.setAadharNumber(person.getAadharNumber());

        List<LandTransactionDto> transactionDtos = person.getLandTransactions().stream()
                .map(this::convertToTransactionDto)
                .collect(Collectors.toList());
        dto.setLandTransactions(transactionDtos);

        return dto;
    }

    private PartnerResponseDto convertToPartnerDto(Partner partner, Long landId) {
        if (partner == null) return null;

        PartnerResponseDto dto = new PartnerResponseDto();
        dto.setId(partner.getId());
        dto.setName(partner.getName());
        dto.setCity(partner.getCity());
        dto.setPhoneNumber(partner.getPhoneNumber());
        dto.setAddharNumber(partner.getAddhar_number());
        dto.setEmail(partner.getEmail());

        // Filter partner's transactions to include only those for the current land
        List<LandTransactionDto> transactionDtos = partner.getLandTransactions().stream()
                .filter(tx -> tx.getLand() != null && tx.getLand().getId().equals(landId))
                .map(this::convertToTransactionDto)
                .collect(Collectors.toList());
        dto.setLandTransactions(transactionDtos);

        return dto;
    }

    private LandTransactionDto convertToTransactionDto(LandTransaction transaction) {
        LandTransactionDto dto = new LandTransactionDto();
        dto.setId(transaction.getId());
        dto.setTransactionAmount(transaction.getTransactionAmount());
        dto.setTransactionDate(transaction.getTransactionDate());
        dto.setNote(transaction.getNote());
        dto.setChange(transaction.getChange());
        dto.setMadeBy(transaction.getMadeBy());
        dto.setStatus(transaction.getStatus());
        dto.setNextPaymentDateForPartner(transaction.getNextPaymentDateForPartner());
        dto.setNextPaymentAmountForPartner(transaction.getNextPaymentAmountForPartner());
        dto.setRemarkForPartner(transaction.getRemarkForPartner());
        return dto;
    }




    public LandResponseDto convertToDtoForPartnerLogin(Land land, Long loggedInPartnerId) {
        LandResponseDto dto = new LandResponseDto();
        dto.setId(land.getId());
        dto.setArea(land.getArea());
        dto.setTokenAmount(land.getTokenAmount());
        dto.setTokenDate(land.getTokenDate());
        dto.setAgreementAmount(land.getAgreementAmount());
        dto.setAgreementDate(land.getAgreementDate());
        dto.setRegistryAmount(land.getRegistryAmount());
        dto.setRegistryDate(land.getRegistryDate());
        dto.setTotalAmount(land.getTotalAmount());
        dto.setReamingAmount(land.getReamingAmount());

        dto.setAddress(convertToAddressDto(land.getAddress()));
        dto.setPurchaser(convertToPurchaserDto(land.getPurchaser()));
        dto.setOwner(convertToOwnerDto(land.getOwner()));

        // ✅ Only include THIS logged-in partner
        if (land.getPartners() != null) {
            List<PartnerResponseDto> partnerDtos = land.getPartners().stream()
                    .filter(p -> p.getId().equals(loggedInPartnerId))
                    .map(p -> convertToPartnerDto(p, land.getId()))
                    .collect(Collectors.toList());
            dto.setPartners(partnerDtos);
        }

        return dto;
    }

}
