package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.CompanyDto.CompanyRequest;
import com.nagpurproperty.NagpurProperty.DTO.CompanyDto.CompanyResponse;
import com.nagpurproperty.NagpurProperty.Entity.Company;
import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
import com.nagpurproperty.NagpurProperty.Mapper.CompanyMapper;
import com.nagpurproperty.NagpurProperty.Repository.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyService {

       private CompanyRepository companyRepository;
       private CompanyMapper companyMapper;

    @Autowired
    public CompanyService(CompanyRepository companyRepository,CompanyMapper companyMapper) {
        this.companyRepository = companyRepository;
        this.companyMapper = companyMapper;
    }


    public CompanyResponse createdCompany(CompanyRequest companyRequest){

        Company company = companyMapper.convertCompanyRequestIntoCompany(companyRequest);
        Company saveCompany = companyRepository.save(company);
        CompanyResponse companyResponse = companyMapper.convertCompanyIntoCompanyResponse(saveCompany);
        return companyResponse;
    }

    public List<CompanyResponse> getAllCompany(){
        List<Company> companies = companyRepository.findAll();

        List<CompanyResponse> companyResponses = companies.stream()
                .map(company -> {
                    CompanyResponse companyResponse = companyMapper.convertCompanyIntoCompanyResponse(company);
                    return companyResponse;
                }).toList();

        return companyResponses;
    }

    public CompanyResponse getCompanyById(Long companyId){

        Company company = companyRepository.findById(companyId)
                .orElseThrow(()-> new ResourceNotFoundException("Company with id : "+companyId+" is not found"));

        CompanyResponse companyResponse = companyMapper.convertCompanyIntoCompanyResponse(company);

        return companyResponse;
    }

    public CompanyResponse updateCompanyById(Long companyId,CompanyRequest companyRequest){
        Company company = companyRepository.findById(companyId)
                .orElseThrow(()-> new ResourceNotFoundException("Company with id : "+companyId+" is not found"));

        company.setCompanyName(companyRequest.getCompanyName());
        company.setAddress(companyRequest.getAddress());
        company.setEmailId(companyRequest.getEmailId());
        company.setPhoneNumber(companyRequest.getPhoneNumber());

        Company saveCompany = companyRepository.save(company);

        CompanyResponse companyResponse = companyMapper.convertCompanyIntoCompanyResponse(saveCompany);

        return companyResponse;
    }

    public String deleteCompanyById(Long companyId){
        Company company = companyRepository.findById(companyId)
                .orElseThrow(()-> new ResourceNotFoundException("Company with id : "+companyId+" is not found"));

        companyRepository.delete(company);

        return "Company delete succefully";
    }
}