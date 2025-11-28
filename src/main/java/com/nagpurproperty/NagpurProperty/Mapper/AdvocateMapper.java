package com.nagpurproperty.NagpurProperty.Mapper;


import com.nagpurproperty.NagpurProperty.DTO.AdvocateDto.AdvocateRequest;
import com.nagpurproperty.NagpurProperty.DTO.AdvocateDto.AdvocateResponse;
import com.nagpurproperty.NagpurProperty.Entity.Advocate;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AdvocateMapper {


    Advocate convertRequestToEntity(AdvocateRequest advocateRequest);

    AdvocateResponse convertEntityToResponse(Advocate advocate);


    List<AdvocateResponse> convertEntityListToResponseList(List<Advocate> advocateList);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateAdvocate(AdvocateRequest advocateRequest, @MappingTarget Advocate advocate);

}
