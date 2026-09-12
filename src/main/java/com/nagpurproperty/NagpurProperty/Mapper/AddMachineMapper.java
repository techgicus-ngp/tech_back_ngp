package com.nagpurproperty.NagpurProperty.Mapper;

import com.nagpurproperty.NagpurProperty.DTO.MachineDto.AddMachineDto;
import com.nagpurproperty.NagpurProperty.Entity.AddMachine;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AddMachineMapper {

//AddMachine toEntity(AddMachineDto dto);
//    AddMachineDto toDto(AddMachine entity);

    AddMachine toEntity(AddMachineDto dto);
    AddMachineDto toDto(AddMachine entity);
}
