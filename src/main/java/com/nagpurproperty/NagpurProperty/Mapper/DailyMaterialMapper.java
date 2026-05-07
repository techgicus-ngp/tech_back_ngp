package com.nagpurproperty.NagpurProperty.Mapper;

import com.nagpurproperty.NagpurProperty.DTO.DailyMaterialDto.DailyMaterialItemDTO;
import com.nagpurproperty.NagpurProperty.DTO.DailyMaterialDto.DailyMaterialResponseDTO;
import com.nagpurproperty.NagpurProperty.Entity.DailyMaterial;
import com.nagpurproperty.NagpurProperty.Entity.DailyMaterialitem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DailyMaterialMapper {

//    @Mapping(target = "materialItems", source = "materialItems")
//    DailyMaterialResponseDTO toDto(DailyMaterial entity);
@Mapping(target = "materialItems", source = "materialItems")
DailyMaterialResponseDTO toDto(DailyMaterial entity);

    DailyMaterialItemDTO toItemDto(DailyMaterialitem item);

    List<DailyMaterialResponseDTO> toDtoList(List<DailyMaterial> entities);
}
