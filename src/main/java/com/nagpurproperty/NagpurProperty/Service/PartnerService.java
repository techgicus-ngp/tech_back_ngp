package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.PartnerDto.PartnerDto;
import com.nagpurproperty.NagpurProperty.Entity.Partner;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.PartnerStatus;
import com.nagpurproperty.NagpurProperty.Repository.PartnerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PartnerService {
    @Autowired
    private PartnerRepository partnerRepository;
    public List<PartnerDto> AllPertner() {
        List<Partner> partners = partnerRepository.findAll();

        return partners.stream().map(partner ->
                new PartnerDto(
                        partner.getId(),
                        partner.getName(),
                        partner.getCity(),
                        partner.getPhoneNumber(),
                        partner.getAddhar_number(),
                        partner.getEmail(),
                        partner.getPartnerStatus()
        )).collect(Collectors.toList());
    }

    public List<PartnerDto> showActivePartner() {
        List<Partner> partners = partnerRepository.findByPartnerStatus(PartnerStatus.ACTIVE);

        return partners.stream().map(partner ->
                  new PartnerDto(
                          partner.getId(),
                          partner.getName(),
                          partner.getCity(),
                          partner.getPhoneNumber(),
                          partner.getAddhar_number(),
                          partner.getEmail(),
                          partner.getPartnerStatus()
                  )).collect(Collectors.toList());
    }

    public List<PartnerDto> showBlockPartner() {
        List<Partner> partners = partnerRepository.findByPartnerStatus(PartnerStatus.BLOCK);
        return partners.stream().map(partner ->
                new PartnerDto(
                        partner.getId(),
                        partner.getName(),
                        partner.getCity(),
                        partner.getPhoneNumber(),
                        partner.getAddhar_number(),
                        partner.getEmail(),
                        partner.getPartnerStatus()
                )).collect(Collectors.toList());
    }

    public Partner blockPartner(Long id) {
        Optional<Partner> partner=partnerRepository.findById(id);
        if(partner.isPresent()){
            Partner partner1=partner.get();
            partner1.setPartnerStatus(PartnerStatus.BLOCK);
            partnerRepository.save(partner1);
            return partner1;
        }else {
            throw new RuntimeException("Partner All Ready block");
        }
    }

    public Partner UnblockPartner(Long id) {
        Optional<Partner> partner=partnerRepository.findById(id);
        if(partner.isPresent()){
            Partner partner1=partner.get();
            partner1.setPartnerStatus(PartnerStatus.ACTIVE);
            partnerRepository.save(partner1);
            return partner1;
        }else {
            throw new RuntimeException("Partner All Ready block");
        }
    }
}
