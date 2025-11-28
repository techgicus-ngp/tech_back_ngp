package com.nagpurproperty.NagpurProperty.Service;


import com.nagpurproperty.NagpurProperty.DTO.AdvocateDto.AdvocateRequest;
import com.nagpurproperty.NagpurProperty.DTO.AdvocateDto.AdvocateResponse;
import com.nagpurproperty.NagpurProperty.Entity.Advocate;
import com.nagpurproperty.NagpurProperty.Exception.DuplicateRecordException;
import com.nagpurproperty.NagpurProperty.Mapper.AdvocateMapper;
import com.nagpurproperty.NagpurProperty.Repository.AdvocateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.lang.module.ResolutionException;
import java.util.ArrayList;
import java.util.List;

@Service
public class AdvocateService {

        private AdvocateRepository advocateRepository;
        private AdvocateMapper advocateMapper;

    @Autowired
    public AdvocateService(AdvocateRepository advocateRepository, AdvocateMapper advocateMapper) {
        this.advocateRepository = advocateRepository;
        this.advocateMapper = advocateMapper;
    }

    public AdvocateResponse createdAdvocate(AdvocateRequest advocateRequest){

        boolean isAdvocateExits = advocateRepository.existsByAdvocateNameIgnoreCaseAndPhone(advocateRequest.getAdvocateName(),advocateRequest.getPhone());

        if(isAdvocateExits){
             throw new DuplicateRecordException("Advocate already registered with name: " + advocateRequest.getAdvocateName() +
                     " and phone number: " + advocateRequest.getPhone());
        }

        Advocate advocate = advocateMapper.convertRequestToEntity(advocateRequest);

        advocateRepository.save(advocate);

        AdvocateResponse advocateResponse = advocateMapper.convertEntityToResponse(advocate);

        return advocateResponse;
    }


    // advocate filter are all, true , false.
    public List<AdvocateResponse> getAllAdvocateByFilter(Boolean advocateStatus){

        List<Advocate> advocates = new ArrayList<>();
        List<AdvocateResponse> advocateResponses = new ArrayList<>();
       if (advocateStatus == null){
           advocates = advocateRepository.findAll();

           advocateResponses = advocateMapper.convertEntityListToResponseList(advocates);

           return advocateResponses;
       } else if (advocateStatus == true) {
           advocates = advocateRepository.findAllByIsActive(advocateStatus);

           advocateResponses = advocateMapper.convertEntityListToResponseList(advocates);

           return advocateResponses;
       }

       advocates = advocateRepository.findAllByIsActive(advocateStatus);

       advocateResponses = advocateMapper.convertEntityListToResponseList(advocates);
       return advocateResponses;
    }


    public  AdvocateResponse getAdvocateById(Long advocateId){
        Advocate advocate = advocateRepository.findById(advocateId)
                .orElseThrow(()-> new ResolutionException("Advocate not found with id : "+advocateId));

        AdvocateResponse advocateResponse = advocateMapper.convertEntityToResponse(advocate);

        return advocateResponse;
    }

    public AdvocateResponse updateAdvocateById(Long advocateId,AdvocateRequest advocateRequest,Boolean advocateStatus){

        Advocate advocate = advocateRepository.findById(advocateId)
                .orElseThrow(()-> new ResolutionException("Advocate not found with id : "+advocateId));

        advocateMapper.updateAdvocate(advocateRequest,advocate);

        advocate.setActive(advocateStatus);

        advocateRepository.save(advocate);

        AdvocateResponse advocateResponse = advocateMapper.convertEntityToResponse(advocate);

        return advocateResponse;
    }


    // when we delete advocate the advocate become in active so -> active field change to false.
    public String deleteAdvocateById(Long advocateId){
        Advocate advocate = advocateRepository.findById(advocateId)
                .orElseThrow(()-> new ResolutionException("Advocate not found with id : "+advocateId));

        advocate.setActive(false);

        advocateRepository.save(advocate);

        return "Advocate status change to inactive";
    }


}
