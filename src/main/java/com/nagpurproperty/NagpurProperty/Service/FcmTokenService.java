package com.nagpurproperty.NagpurProperty.Service;


import com.nagpurproperty.NagpurProperty.Entity.Partner;
import com.nagpurproperty.NagpurProperty.Entity.PartnerFcmToken;
import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
import com.nagpurproperty.NagpurProperty.Repository.PartnerFcmTokenRepository;
import com.nagpurproperty.NagpurProperty.Repository.PartnerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FcmTokenService {

       private PartnerFcmTokenRepository partnerFcmTokenRepository;
       private PartnerRepository partnerRepository;

    @Autowired
    public FcmTokenService(PartnerFcmTokenRepository partnerFcmTokenRepository, PartnerRepository partnerRepository) {
        this.partnerFcmTokenRepository = partnerFcmTokenRepository;
        this.partnerRepository = partnerRepository;
    }

    public void saveToken(Long partnerId,String token){
        Optional<Partner> partnerOpt = partnerRepository.findById(partnerId);

        if (partnerOpt.isPresent()){
            Partner partner = partnerOpt.get();

            Optional<PartnerFcmToken> existingToken = partnerFcmTokenRepository.findByFcmTokenAndPartner(token,partner);

            if (existingToken.isEmpty()){
                PartnerFcmToken newToken = new PartnerFcmToken();
                newToken.setFcmToken(token);
                newToken.setPartner(partner);

                partnerFcmTokenRepository.save(newToken);
            }
        }else{
            throw new ResourceNotFoundException("Partner not found with id : "+partnerId);
        }
    }


    public List<String> getFcmTokenByPartnerEmail(String email){
        return partnerFcmTokenRepository.findByPartner_Email(email)
                .stream()
                .map(PartnerFcmToken::getFcmToken)
                .toList();
    }
}