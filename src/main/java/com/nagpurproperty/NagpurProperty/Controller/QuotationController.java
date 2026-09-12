package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.QuotationDto.QuotationRequestDTO;
import com.nagpurproperty.NagpurProperty.Entity.Quotation;
import com.nagpurproperty.NagpurProperty.Repository.QuotationRepository;
import com.nagpurproperty.NagpurProperty.Service.QuotationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quotation")
@PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
public class QuotationController {
    @Autowired
    private QuotationRepository quotationRepository;
    @Autowired
    private QuotationService quotationService;

    @PostMapping("/create")
    public ResponseEntity<Quotation> createQuotation(@RequestBody QuotationRequestDTO dto) {
        Quotation quotation = quotationService.createQuotation(dto);
        return ResponseEntity.ok(quotation);
    }

    @GetMapping("/allQuotationList")
    public ResponseEntity<List<Quotation>> showAllQuotation(){
        List<Quotation> allQuotationList =quotationService.showAllQuotation();
        return ResponseEntity.ok(allQuotationList);
    }

    @GetMapping("/Quotation/{id}")
    public ResponseEntity<Quotation> showQuotationById(@PathVariable  Long id){
        Quotation quotation=quotationService.showQuotationById(id);
        return ResponseEntity.ok(quotation);
    }

    @PutMapping("/updateQuotation/{id}")
    public ResponseEntity<Quotation> updateQuotation(@PathVariable Long id,@RequestBody QuotationRequestDTO dto){
        Quotation updateQuotation=quotationService.updateQuotation(id,dto);
        return ResponseEntity.ok(updateQuotation);

    }

    @GetMapping("/by-layout/{layoutId}")
    public List<Quotation> getQuotationsByLayoutId(@PathVariable Long layoutId) {
        return quotationRepository.findByLayoutId(layoutId);
    }
}
