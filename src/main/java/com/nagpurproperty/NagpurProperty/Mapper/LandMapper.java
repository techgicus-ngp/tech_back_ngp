package com.nagpurproperty.NagpurProperty.Mapper;

import com.nagpurproperty.NagpurProperty.DTO.AddressDto.AddressRequestDto;
import com.nagpurproperty.NagpurProperty.DTO.LandDto.LandRequestDto;
import com.nagpurproperty.NagpurProperty.DTO.OwnerDto.OwnerRequestDto;
import com.nagpurproperty.NagpurProperty.DTO.PartnerDto.PartnerRequestDto;
import com.nagpurproperty.NagpurProperty.DTO.PurchaserDto.PurchaserRequestDto;
import com.nagpurproperty.NagpurProperty.Entity.Address;
import com.nagpurproperty.NagpurProperty.Entity.Land;
import com.nagpurproperty.NagpurProperty.Entity.Partner;
import com.nagpurproperty.NagpurProperty.Entity.Person;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.time.LocalDate;

@Mapper(componentModel = "spring")
public interface
LandMapper {
    Address toAddress(AddressRequestDto dto);
    Person toPerson(PurchaserRequestDto dto);
    Person toPerson(OwnerRequestDto dto);
    //@Mapping(target = "paymentDate", expression = "java(parseDate(dto.getPaymentDate()))")
    Partner toPartner(PartnerRequestDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "address", ignore = true)
    @Mapping(target = "purchaser", ignore = true)
    @Mapping(target = "owner", ignore = true)
    @Mapping(target = "partners", ignore = true)
    @Mapping(target = "reamingAmount", expression = "java(dto.getTotalAmount() - (dto.getAgreementAmount() + dto.getTokenAmount()+dto.getRegistryAmount()))")
    Land toLand(LandRequestDto dto);

//    @Mapping(target = "id", ignore = true)
//    @Mapping(target = "address", ignore = true)
//    @Mapping(target = "purchaser", ignore = true)
//    @Mapping(target = "owner", ignore = true)
//    @Mapping(target = "partners", ignore = true)
//    @Mapping(
//            target = "remainingAmount",
//            expression = "java((dto.getTotalAmount() != null ? dto.getTotalAmount() : 0.0) - " +
//                    "((dto.getAgreementAmount() != null ? dto.getAgreementAmount() : 0.0) + " +
//                    "(dto.getTokenAmount() != null ? dto.getTokenAmount() : 0.0) + " +
//                    "(dto.getRegistryAmount() != null ? dto.getRegistryAmount() : 0.0)))"
//    )
//    Land toLand(LandRequestDto dto);

    default LocalDate parseDate(String date) {
        return (date == null || date.isBlank()) ? null : LocalDate.parse(date);
    }
}
