package com.nagpurproperty.NagpurProperty.Mapper;

import com.nagpurproperty.NagpurProperty.DTO.QuotationDto.QuotationRequestDTO;
import com.nagpurproperty.NagpurProperty.Entity.Quotation;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface QuotationMapper {

    @Mapping(target = "layout", ignore = true) // We'll set it manually in service
    Quotation toEntity(QuotationRequestDTO dto);

    @Mapping(target = "layout", ignore = true)
    void updateQuotationFromDto(QuotationRequestDTO dto, @MappingTarget Quotation quotation);
}
