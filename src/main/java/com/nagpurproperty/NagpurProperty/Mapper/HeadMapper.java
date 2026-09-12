package com.nagpurproperty.NagpurProperty.Mapper;

import com.nagpurproperty.NagpurProperty.DTO.HeadDto.HeadRequest;
import com.nagpurproperty.NagpurProperty.DTO.HeadDto.HeadResponse;
import com.nagpurproperty.NagpurProperty.Entity.Head;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface HeadMapper {
    Head convertHeadRequestIntoHead(HeadRequest headRequest);


    HeadResponse convertHeadIntoHeadResponse(Head head);
}

