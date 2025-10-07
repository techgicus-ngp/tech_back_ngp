package com.nagpurproperty.NagpurProperty.Mapper;


import com.nagpurproperty.NagpurProperty.DTO.BankDetailDto.BankDetailRequest;
import com.nagpurproperty.NagpurProperty.DTO.BankDetailDto.BankDetailResponse;
import com.nagpurproperty.NagpurProperty.Entity.BankDetails;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface BankDetailMapper {

    BankDetails convertBankDetailRequestIntoBankDetails(BankDetailRequest bankDetailRequest);

    BankDetailResponse convertBankDetailIntoBankDetailResponse(BankDetails bankDetails);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateBankDetail(BankDetailRequest bankDetailRequest, @MappingTarget BankDetails bankDetails);
}
