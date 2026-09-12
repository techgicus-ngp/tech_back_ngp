package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.PartyDto.PartyRequest;
import com.nagpurproperty.NagpurProperty.DTO.PartyDto.PartyResponse;
import com.nagpurproperty.NagpurProperty.Entity.Party;
import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
import com.nagpurproperty.NagpurProperty.Mapper.PartyMapper;
import com.nagpurproperty.NagpurProperty.Repository.PartyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PartyService {

       private PartyRepository partyRepository;
       private PartyMapper partyMapper;

    @Autowired
    public PartyService(PartyRepository partyRepository, PartyMapper partyMapper) {
        this.partyRepository = partyRepository;
        this.partyMapper = partyMapper;
    }

    public PartyResponse createParty(PartyRequest partyRequest){
        Party party =partyMapper.convertPartyRequestIntoParty(partyRequest);
        Party saveParty = partyRepository.save(party);

        PartyResponse partyResponse = partyMapper.convertPartyIntoPartyResponse(saveParty);

        return partyResponse;
    }


    public PartyResponse getPartyById(Long partyId){
        Party party = partyRepository.findById(partyId)
                .orElseThrow(()-> new ResourceNotFoundException("Party not found by id : "+partyId));

        PartyResponse partyResponse = partyMapper.convertPartyIntoPartyResponse(party);

        return partyResponse;
    }


    public PartyResponse updatePartyById(Long partyId,PartyRequest partyRequest){
        Party party = partyRepository.findById(partyId)
                .orElseThrow(()-> new ResourceNotFoundException("Party not found with id : "+partyId));

        partyMapper.updateParty(partyRequest,party);

        Party saveParty = partyRepository.save(party);

        PartyResponse partyResponse = partyMapper.convertPartyIntoPartyResponse(saveParty);

        return partyResponse;
    }


    public String deletePartyById(Long partyId){
        Party party = partyRepository.findById(partyId)
                .orElseThrow(()-> new ResourceNotFoundException("Party not found with id : "+partyId));

        partyRepository.delete(party);

        return "Party delete succefully.";
    }


    public List<PartyResponse> getParties(){
        List<Party> parties = partyRepository.findAll();

        List<PartyResponse> partyResponses = partyMapper.convertPartiesIntoPartyResponses(parties);

        return partyResponses;
    }

//    public PartyResponse createdPartyInCompany(Long companyId,PartyRequest partyRequest){
//
//        Company company = companyRepository.findById(companyId)
//                .orElseThrow(()-> new ResourceNotFoundException("Company with id : "+companyId+" is not found"));
//
//        Party party = partyMapper.convertPartyRequestIntoParty(partyRequest);
//        party.setCompany(company);
//
//        Party saveParty = partyRepository.save(party);
//
//        PartyResponse partyResponse = partyMapper.convertPartyIntoPartyResponse(saveParty);
//
//        return partyResponse;
//    }
//
//    public List<PartyResponse> getAllPartyByCompanyId(Long companyId){
//
//        Company company = companyRepository.findById(companyId)
//                .orElseThrow(()-> new ResourceNotFoundException("Company with id : "+companyId+" is not found"));
//
//        List<Party> partyList = partyRepository.findAllByCompany(company);
//
//        List<PartyResponse> partyResponses = partyList.stream()
//                .map(party -> {
//                    PartyResponse partyResponse = partyMapper.convertPartyIntoPartyResponse(party);
//                    return partyResponse;
//                }).toList();
//
//        return partyResponses;
//    }
//
//    public PartyResponse getPartyById(Long partyId){
//
//        Party party = partyRepository.findById(partyId)
//                .orElseThrow(()-> new ResourceNotFoundException("Party with id : "+partyId+" is not found"));
//
//        PartyResponse partyResponse = partyMapper.convertPartyIntoPartyResponse(party);
//
//        return partyResponse;
//    }
//
//    public PartyResponse updatePartyById(Long partyId,PartyRequest partyRequest){
//        Party party = partyRepository.findById(partyId)
//                .orElseThrow(()-> new ResourceNotFoundException("Party with id : "+partyId+" is not found"));
//
//        party.setAccountName(partyRequest.getAccountName());
//        party.setAccountHolder(partyRequest.getAccountHolder());
//        party.setAccountAddress(partyRequest.getAccountAddress());
//        party.setGstnNo(partyRequest.getGstnNo());
//        party.setContactNo(partyRequest.getContactNo());
//        party.setEmailId(partyRequest.getEmailId());
//        party.setBankName(partyRequest.getBankName());
//        party.setBankAccount(partyRequest.getBankAccount());
//        party.setAccountType(partyRequest.getAccountType());
//        party.setAccountIFSC(partyRequest.getAccountIFSC());
//        party.setAccountBranch(partyRequest.getAccountBranch());
//
//        Party saveParty = partyRepository.save(party);
//
//        PartyResponse partyResponse = partyMapper.convertPartyIntoPartyResponse(saveParty);
//
//        return partyResponse;
//
//    }
//
//    public String deletePartyById(Long partyId){
//
//        Party party = partyRepository.findById(partyId)
//                .orElseThrow(()-> new ResourceNotFoundException("Party with id : "+partyId+" is not found"));
//
//        partyRepository.delete(party);
//
//        return "Party delete succefully";
//    }

}