package com.nagpurproperty.NagpurProperty.Mapper;

import com.nagpurproperty.NagpurProperty.DTO.LeadDto.RequestDto.LeadResquestDto;
import com.nagpurproperty.NagpurProperty.DTO.LeadDto.RequestDto.UpdateLeadRequestDto;
import com.nagpurproperty.NagpurProperty.DTO.LeadDto.ResponseDto.LeadLogResponseDto;
import com.nagpurproperty.NagpurProperty.DTO.LeadDto.ResponseDto.LeadResponse;
import com.nagpurproperty.NagpurProperty.Entity.Lead;
import com.nagpurproperty.NagpurProperty.Entity.LeadLog;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface LeadMapper {

//    @Mapping(target = "id", ignore = true)
//    void updateLeadFromDto(LeadResquestDto dto, @MappingTarget Lead lead);



//    void updateLeadFromDto(LeadResquestDto dto, @MappingTarget Lead lead);
//void updateLeadFromDto(LeadResquestDto dto, @MappingTarget Lead lead);

    void updateLeadFromDto(UpdateLeadRequestDto dto, @MappingTarget Lead lead);


    // Optional: mapping from dto to entity
    Lead toEntity(LeadResquestDto dto);

    // Convert log DTO to entity

    LeadResponse convertEntityToResponse(Lead lead);

}
