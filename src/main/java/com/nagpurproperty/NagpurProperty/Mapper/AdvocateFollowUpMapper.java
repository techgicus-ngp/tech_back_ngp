package com.nagpurproperty.NagpurProperty.Mapper;

import com.nagpurproperty.NagpurProperty.DTO.AdvocateAssignmentFollowUpDto.AdvocateFollowUpRequest;
import com.nagpurproperty.NagpurProperty.DTO.AdvocateAssignmentFollowUpDto.AdvocateFollowUpResponse;
import com.nagpurproperty.NagpurProperty.Entity.AdvocateFollowUp;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface AdvocateFollowUpMapper {

//    AdvocateFollowUp convertRequestIntoEntity(AdvocateFollowUpRequest request);
//
//    AdvocateFollowUpResponse convertEntityToResponse(AdvocateFollowUp advocateFollowUp);
//
//
//    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
//    void updateFollowUp(AdvocateFollowUpRequest followUpRequest, @MappingTarget AdvocateFollowUp advocateFollowUp);

    AdvocateFollowUp convertRequestIntoEntity(AdvocateFollowUpRequest request);

    AdvocateFollowUpResponse convertEntityToResponse(AdvocateFollowUp advocateFollowUp);


    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateFollowUp(AdvocateFollowUpRequest followUpRequest, @MappingTarget AdvocateFollowUp advocateFollowUp);
}
