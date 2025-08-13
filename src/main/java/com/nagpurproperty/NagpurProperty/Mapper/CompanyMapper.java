package com.nagpurproperty.NagpurProperty.Mapper;

import com.nagpurproperty.NagpurProperty.DTO.CompanyDto.CompanyRequest;
import com.nagpurproperty.NagpurProperty.DTO.CompanyDto.CompanyResponse;
import com.nagpurproperty.NagpurProperty.Entity.Company;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CompanyMapper {

    Company convertCompanyRequestIntoCompany(CompanyRequest companyRequest);

    CompanyResponse convertCompanyIntoCompanyResponse(Company company);
}