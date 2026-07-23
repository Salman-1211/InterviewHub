package com.interviewhub.companymapping.service;

import com.interviewhub.company.dto.response.CompanyResponse;
import com.interviewhub.companymapping.dto.request.AssignCompanyRequest;
import com.interviewhub.companymapping.dto.response.QuestionCompanyResponse;

import java.util.List;
import java.util.UUID;

public interface QuestionCompanyService {

    QuestionCompanyResponse assignCompany(
            UUID questionId,
            AssignCompanyRequest request
    );
    List<QuestionCompanyResponse> getCompaniesByQuestion(UUID questionId);

    void removeCompany(UUID questionId, UUID companyId);
}
