package com.interviewhub.company.service;

import com.interviewhub.company.dto.request.CreateCompanyRequest;
import com.interviewhub.company.dto.response.CompanyResponse;

import java.util.List;
import java.util.UUID;

public interface CompanyService {
    CompanyResponse createCompany(CreateCompanyRequest request);

    List<CompanyResponse> getAllCompanies();

}
