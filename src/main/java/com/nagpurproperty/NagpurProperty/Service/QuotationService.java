package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.QuotationDto.QuotationRequestDTO;
import com.nagpurproperty.NagpurProperty.Entity.Layout;
import com.nagpurproperty.NagpurProperty.Entity.Quotation;
import com.nagpurproperty.NagpurProperty.Mapper.QuotationMapper;
import com.nagpurproperty.NagpurProperty.Repository.LayoutRepository;
import com.nagpurproperty.NagpurProperty.Repository.QuotationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuotationService {

    @Autowired
    private QuotationRepository quotationRepository;

    @Autowired
    private LayoutRepository layoutRepository;

    @Autowired
    private QuotationMapper quotationMapper;

    public Quotation createQuotation(QuotationRequestDTO dto) {
        Quotation quotation = quotationMapper.toEntity(dto);

        Layout layout = layoutRepository.findById(dto.getLayoutId())
                .orElseThrow(() -> new RuntimeException("Layout not found"));

        quotation.setLayout(layout);

        return quotationRepository.save(quotation);
    }

    public List<Quotation> showAllQuotation() {
        return quotationRepository.findAll();
    }

    public Quotation showQuotationById(Long id) {
        return quotationRepository.findById(id).get();
    }

    public Quotation updateQuotation(Long id, QuotationRequestDTO dto) {
        Quotation quotation = quotationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quotation not found"));

        // MapStruct update (partial update into existing entity)
        quotationMapper.updateQuotationFromDto(dto, quotation);

        // Update Layout if provided
        if (dto.getLayoutId() != null) {
            Layout layout = layoutRepository.findById(dto.getLayoutId())
                    .orElseThrow(() -> new RuntimeException("Layout not found"));
            quotation.setLayout(layout);
        }

        return quotationRepository.save(quotation);
    }
}
