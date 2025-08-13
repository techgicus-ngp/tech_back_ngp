package com.nagpurproperty.NagpurProperty.Mapper;

import com.nagpurproperty.NagpurProperty.DTO.PartyDto.PartyRequest;
import com.nagpurproperty.NagpurProperty.DTO.PartyDto.PartyResponse;
import com.nagpurproperty.NagpurProperty.Entity.Party;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PartyMapper {

    Party convertPartyRequestIntoParty(PartyRequest partyRequest);

    PartyResponse convertPartyIntoPartyResponse(Party party);
}