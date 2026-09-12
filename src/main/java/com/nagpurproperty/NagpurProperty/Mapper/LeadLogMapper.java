package com.nagpurproperty.NagpurProperty.Mapper;


import com.nagpurproperty.NagpurProperty.DTO.LeadDto.RequestDto.AddLeadLogRequest;
import com.nagpurproperty.NagpurProperty.DTO.LeadDto.ResponseDto.LeadLogResponse;
import com.nagpurproperty.NagpurProperty.Entity.LeadLog;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface LeadLogMapper {

//    LeadLog convertRequestToEntity(AddLeadLogRequest addLeadLogRequest);
//LeadLog convertRequestToEntity(AddLeadLogRequest addLeadLogRequest);
//
//LeadLogResponse convertEntityToResponse(LeadLog leadLog);
//
//    List<LeadLogResponse> convertEntityListToResponseList(List<LeadLog> leadLogList);

    LeadLog convertRequestToEntity(AddLeadLogRequest addLeadLogRequest);

    LeadLogResponse convertEntityToResponse(LeadLog leadLog);

    List<LeadLogResponse> convertEntityListToResponseList(List<LeadLog> leadLogList);


}
