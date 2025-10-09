package com.nagpurproperty.NagpurProperty.Mapper;

import com.nagpurproperty.NagpurProperty.DTO.PartyDto.PartyRequest;
import com.nagpurproperty.NagpurProperty.DTO.PartyDto.PartyResponse;
import com.nagpurproperty.NagpurProperty.Entity.Party;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PartyMapper {

//    Party convertPartyRequestIntoParty(PartyRequest partyRequest);
//
//    PartyResponse convertPartyIntoPartyResponse(Party party);

    Party convertPartyRequestIntoParty(PartyRequest partyRequest);
    PartyResponse convertPartyIntoPartyResponse(Party party);

    List<PartyResponse> convertPartiesIntoPartyResponses(List<Party> parties);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateParty(PartyRequest partyRequest, @MappingTarget Party party);
}