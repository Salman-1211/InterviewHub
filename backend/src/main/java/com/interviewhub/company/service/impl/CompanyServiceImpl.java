package com.interviewhub.company.service.impl;

import com.interviewhub.common.exception.BadRequestException;
import com.interviewhub.company.dto.request.CreateCompanyRequest;
import com.interviewhub.company.dto.response.CompanyResponse;
import com.interviewhub.company.entity.Company;
import com.interviewhub.company.mapper.CompanyMapper;
import com.interviewhub.company.repository.CompanyRepository;
import com.interviewhub.company.service.CompanyService;
import com.interviewhub.companymapping.entity.QuestionCompany;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class CompanyServiceImpl implements CompanyService {
    private final CompanyRepository companyRepository;
    private final CompanyMapper companyMapper;

    @Override
    public CompanyResponse createCompany(CreateCompanyRequest request) {

        if (companyRepository.existsByNameIgnoreCase(request.getName())) {
            throw new BadRequestException("Company already exists.");
        }

        Company company = companyMapper.toEntity(request);

        Company savedCompany = companyRepository.save(company);

        return companyMapper.toResponse(savedCompany);
    }
    @Override
    public List<CompanyResponse> getAllCompanies() {
        return companyRepository.findAll()
                .stream()
                .map(companyMapper::toResponse)
                .toList();
    }


}
