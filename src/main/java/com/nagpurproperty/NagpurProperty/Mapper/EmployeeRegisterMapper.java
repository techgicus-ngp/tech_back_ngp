package com.nagpurproperty.NagpurProperty.Mapper;

import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.request.EmployeeRegisterRequest;
import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.EmployeeRegisterResponse;
import com.nagpurproperty.NagpurProperty.Entity.EmployeeRegister;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EmployeeRegisterMapper {

EmployeeRegister convertEmployeeRegisterRequestIntoEmployeeRegister(EmployeeRegisterRequest employeeRegisterRequest);


@Mapping(target = "employeeZone",source = "employeeZone")
EmployeeRegisterResponse convertEmployeeRegisterIntoEmployeeRegisterResponse(EmployeeRegister employeeRegister);
}