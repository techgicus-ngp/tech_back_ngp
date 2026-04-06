package com.nagpurproperty.NagpurProperty.Mapper;

import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.request.EngineerDto;
import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.response.EngineerResponse;
import com.nagpurproperty.NagpurProperty.Entity.Engineer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EngineerMapper {

//    Engineer toEntity(EngineerDto dto);
//
//    EngineerResponse toResponse(Engineer engineer);

    Engineer toEntity(EngineerDto dto);

    //EngineerResponse toResponse(Engineer engineer);
    EngineerResponse toResponse(Engineer engineer);


}
