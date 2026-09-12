package com.nagpurproperty.NagpurProperty.Mapper;

import com.nagpurproperty.NagpurProperty.DTO.LandDto.LandTransactions.LandTransactionDto;
import com.nagpurproperty.NagpurProperty.Entity.LandTransaction;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LandTransactionMapper {
    LandTransaction toEntity(LandTransactionDto dto);
}
