package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.PartnerDto.PartnerDto;
import com.nagpurproperty.NagpurProperty.Entity.Admin;
import com.nagpurproperty.NagpurProperty.Entity.Partner;
import com.nagpurproperty.NagpurProperty.Security.JwtService;
import com.nagpurproperty.NagpurProperty.Service.AdminService;
import com.nagpurproperty.NagpurProperty.Service.PartnerService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PartnerController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private PartnerService partnerService;
    @Autowired
    private JwtService jwtService;
    @PostConstruct
    public void initRoleAndUser() {
        adminService.initRoleAndUser();
    }


    @PostMapping("/registerPartner")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<Partner> registerNewPartner(@RequestBody PartnerDto partnerDto) {
        Partner partner = adminService.registerPartner(partnerDto);
        return ResponseEntity.ok(partner);
    }

    @GetMapping("/AllPartner-show")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<List<PartnerDto>> getAllPartner(){
        List<PartnerDto> partners=partnerService.AllPertner();
        return ResponseEntity.ok(partners);
    }

    @GetMapping("/show-ActivePartner")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<List<PartnerDto>> showActivePartner(){
        List<PartnerDto> partnerDtos=partnerService.showActivePartner();
        return ResponseEntity.ok(partnerDtos);
    }

    @GetMapping("/show-BlockPartner")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<List<PartnerDto>> showBlockPartner(){
        List<PartnerDto> partnerDtos=partnerService.showBlockPartner();
        return ResponseEntity.ok(partnerDtos);
    }

    @PostMapping("/blockPartner/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<Partner> blockPartner(@PathVariable("id") Long id){
        Partner blockPartner=partnerService.blockPartner(id);
        if(blockPartner!=null){
            return ResponseEntity.ok(blockPartner);
        }else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/UnblockPartner/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<Partner> UnblockPartner(@PathVariable("id") Long id){
        Partner blockPartner=partnerService.UnblockPartner(id);
        if(blockPartner!=null){
            return ResponseEntity.ok(blockPartner);
        }else {
            return ResponseEntity.notFound().build();
        }
    }
    @GetMapping("/getPartner/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<Partner> getPartnerById(@PathVariable("id") Long id) {
        Partner partner = adminService.getPartnerById(id);
        return ResponseEntity.ok(partner);
    }
    @PutMapping("/updatePartner/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<Partner> updatePartner(
            @PathVariable("id") Long id,
            @RequestBody PartnerDto partnerDto) {
        Partner updated = adminService.updatePartner(id, partnerDto);
        return ResponseEntity.ok(updated);
    }

}
