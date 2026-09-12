package com.nagpurproperty.NagpurProperty.Mapper;

import com.nagpurproperty.NagpurProperty.DTO.TransactionDto.TransactionResponse;
import com.nagpurproperty.NagpurProperty.Entity.Transaction;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TransactionMapper {

//    TransactionResponse convertTransactionIntoTransactionResponse(Transaction transaction);

    TransactionResponse convertTransactionIntoResponse(Transaction transaction);


}