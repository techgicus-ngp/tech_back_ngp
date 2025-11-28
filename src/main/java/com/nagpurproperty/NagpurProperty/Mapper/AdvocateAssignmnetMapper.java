package com.nagpurproperty.NagpurProperty.Mapper;


import com.nagpurproperty.NagpurProperty.DTO.AdvocateAssignmentDto.AdvocateAssignmentRequest;
import com.nagpurproperty.NagpurProperty.DTO.AdvocateAssignmentDto.AdvocateAssignmentResponse;
import com.nagpurproperty.NagpurProperty.Entity.AdvocateAssignment;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AdvocateAssignmnetMapper {

     AdvocateAssignment convertRequestToEntity(AdvocateAssignmentRequest request);

     AdvocateAssignmentResponse convertEntityToResponse(AdvocateAssignment advocateAssignment);
}
