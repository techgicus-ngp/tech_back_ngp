package com.nagpurproperty.NagpurProperty.Mapper;


import com.nagpurproperty.NagpurProperty.DTO.LeadDto.RequestDto.AddLeadLogRequest;
import com.nagpurproperty.NagpurProperty.Entity.LeadLog;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LeadLogMapper {

//    LeadLog convertRequestToEntity(AddLeadLogRequest addLeadLogRequest);
LeadLog convertRequestToEntity(AddLeadLogRequest addLeadLogRequest);
}
