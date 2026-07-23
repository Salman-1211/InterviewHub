package com.interviewhub.companymapping.service.impl;

import com.interviewhub.common.exception.BadRequestException;
import com.interviewhub.common.exception.ResourceNotFoundException;
import com.interviewhub.company.dto.response.CompanyResponse;
import com.interviewhub.company.entity.Company;
import com.interviewhub.company.repository.CompanyRepository;
import com.interviewhub.companymapping.dto.request.AssignCompanyRequest;
import com.interviewhub.companymapping.dto.response.QuestionCompanyResponse;
import com.interviewhub.companymapping.entity.QuestionCompany;
import com.interviewhub.companymapping.mapper.QuestionCompanyMapper;
import com.interviewhub.companymapping.repository.QuestionCompanyRepository;
import com.interviewhub.companymapping.service.QuestionCompanyService;
import com.interviewhub.question.entity.Question;
import com.interviewhub.question.repository.QuestionRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class QuestionCompanyServiceImpl
        implements QuestionCompanyService {

    private final QuestionRepository questionRepository;
    private final CompanyRepository companyRepository;
    private final QuestionCompanyRepository repository;
    private final QuestionCompanyMapper mapper;

    @Override
    public QuestionCompanyResponse assignCompany(
            UUID questionId,
            AssignCompanyRequest request) {

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Question not found"));

        Company company = companyRepository.findById(request.getCompanyId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Company not found"));

        repository.findByQuestionAndCompany(question, company)
                .ifPresent(qc -> {
                    throw new BadRequestException(
                            "Company already assigned to question");
                });

        QuestionCompany entity = QuestionCompany.builder()
                .question(question)
                .company(company)
                .interviewRound(request.getInterviewRound())
                .frequency(request.getFrequency())
                .lastAskedYear(request.getLastAskedYear())
                .build();

        QuestionCompany saved = repository.save(entity);

        return mapper.toResponse(saved);
    }
    @Override
    @Transactional(readOnly = true)
    public List<QuestionCompanyResponse> getCompaniesByQuestion(UUID questionId) {

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Question not found"));

        return repository.findByQuestion(question)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public void removeCompany(UUID questionId, UUID companyId) {

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Question not found"));

        Company company = companyRepository.findById(companyId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Company not found"));

        QuestionCompany mapping = repository
                .findByQuestionAndCompany(question, company)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Mapping not found"));

        repository.delete(mapping);
    }
}
