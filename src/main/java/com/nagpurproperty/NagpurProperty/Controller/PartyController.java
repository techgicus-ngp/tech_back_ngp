package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.PartyDto.PartyRequest;
import com.nagpurproperty.NagpurProperty.DTO.PartyDto.PartyResponse;
import com.nagpurproperty.NagpurProperty.Service.PartyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PartyController {

     private PartyService partyService;

    @Autowired
    public PartyController(PartyService partyService) {
        this.partyService = partyService;
    }


    @PostMapping("/create-party")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Accountant')")
    public ResponseEntity<PartyResponse> createParty(@RequestBody PartyRequest partyRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(partyService.createParty(partyRequest));
    }


    @GetMapping("/party/{partyId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Accountant')")
    public ResponseEntity<PartyResponse> getPartyById(@PathVariable Long partyId){
        return ResponseEntity.ok(partyService.getPartyById(partyId));
    }


    @PutMapping("/party/{partyId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Accountant')")
    public ResponseEntity<PartyResponse> updatePartyById(@PathVariable Long partyId,@RequestBody PartyRequest partyRequest){
        return ResponseEntity.ok(partyService.updatePartyById(partyId,partyRequest));
    }

    @DeleteMapping("/party/{partyId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Accountant')")
    public ResponseEntity<String> deletePartyById(@PathVariable Long partyId){
        return ResponseEntity.ok(partyService.deletePartyById(partyId));
    }


    @GetMapping("/parties")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Accountant')")
    public ResponseEntity<List<PartyResponse>> getParties(){
        return ResponseEntity.ok(partyService.getParties());
    }

//    @PostMapping("/company/{companyId}/created-party")
//    @PreAuthorize("hasRole('Admin')")
//    public ResponseEntity<PartyResponse> createdPartyInCompany(@PathVariable Long companyId, @RequestBody PartyRequest partyRequest){
//        return ResponseEntity.ok(partyService.createdPartyInCompany(companyId,partyRequest));
//    }
//
//
//    @GetMapping("/company/{companyId}/get-parties")
//    @PreAuthorize("hasRole('Admin')")
//    public ResponseEntity<List<PartyResponse>> getAllPartyByCompanyId(@PathVariable Long companyId){
//        return ResponseEntity.ok(partyService.getAllPartyByCompanyId(companyId));
//    }
//
//
//    @GetMapping("/party/{partyId}")
//    @PreAuthorize("hasRole('Admin')")
//    public ResponseEntity<PartyResponse> getPartyById(@PathVariable Long partyId){
//        return ResponseEntity.ok(partyService.getPartyById(partyId));
//    }
//
//
//    @PutMapping("/party/{partyId}")
//    @PreAuthorize("hasRole('Admin')")
//    public ResponseEntity<PartyResponse> updatePartyById(@PathVariable Long partyId,@RequestBody PartyRequest partyRequest){
//        return ResponseEntity.ok(partyService.updatePartyById(partyId,partyRequest));
//    }
//
//
//    @DeleteMapping("/party/{partyId}")
//    @PreAuthorize("hasRole('Admin')")
//    public ResponseEntity<String> deletePartyById(@PathVariable Long partyId){
//      return ResponseEntity.ok(partyService.deletePartyById(partyId));
//    }

}