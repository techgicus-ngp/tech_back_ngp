package com.nagpurproperty.NagpurProperty.Mapper;


import com.nagpurproperty.NagpurProperty.DTO.BankDetailDto.BankDetailRequest;
import com.nagpurproperty.NagpurProperty.DTO.BankDetailDto.BankDetailResponse;
import com.nagpurproperty.NagpurProperty.DTO.BankDetailDto.BankDetailResponseWithTodayTrasactionSummary;
import com.nagpurproperty.NagpurProperty.Entity.BankDetails;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BankDetailMapper {

    BankDetails convertBankDetailRequestIntoBankDetails(BankDetailRequest bankDetailRequest);

    BankDetailResponseWithTodayTrasactionSummary convertBankDetailIntoBankDetailResponse(BankDetails bankDetails);

    BankDetailResponse convertEntityToResponse(BankDetails bankDetails);

    List<BankDetailResponse> convertEntityListToResponseList(List<BankDetails> bankDetailsList);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateBankDetail(BankDetailRequest bankDetailRequest, @MappingTarget BankDetails bankDetails);
}
