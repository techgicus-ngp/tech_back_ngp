package com.nagpurproperty.NagpurProperty.Mapper;

import com.nagpurproperty.NagpurProperty.DTO.LayoutDto.LayoutRequestDto;
import com.nagpurproperty.NagpurProperty.Entity.Layout;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LayoutMapper {
//    Layout toEntity(LayoutRequestDto layoutRequestDto);
Layout toEntity(LayoutRequestDto layoutRequestDto);
}
