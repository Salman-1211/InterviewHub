package com.interviewhub.company.mapper;

import com.interviewhub.company.dto.request.CreateCompanyRequest;
import com.interviewhub.company.dto.response.CompanyResponse;
import com.interviewhub.company.entity.Company;
import org.springframework.stereotype.Component;

@Component
public class CompanyMapper {

    public Company toEntity(CreateCompanyRequest request) {

        Company company = new Company();

        company.setName(request.getName());
        company.setLogoUrl(request.getLogoUrl());
        company.setWebsite(request.getWebsite());
        company.setActive(request.getActive());

        return company;
    }

    public CompanyResponse toResponse(Company company) {

        return CompanyResponse.builder()
                .id(company.getId())
                .name(company.getName())
                .logoUrl(company.getLogoUrl())
                .website(company.getWebsite())
                .active(company.getActive())
                .createdAt(company.getCreatedAt())
                .updatedAt(company.getUpdatedAt())
                .build();
    }

}
