package com.interviewhub.mockinterview.service.impl;


import com.interviewhub.auth.entity.User;
import com.interviewhub.auth.security.SecurityUtils;
import com.interviewhub.common.enums.Difficulty;
import com.interviewhub.common.exception.BadRequestException;
import com.interviewhub.common.exception.ResourceNotFoundException;
import com.interviewhub.company.entity.Company;
import com.interviewhub.company.repository.CompanyRepository;
import com.interviewhub.companymapping.entity.QuestionCompany;
import com.interviewhub.companymapping.repository.QuestionCompanyRepository;
import com.interviewhub.mockinterview.dto.request.CreateMockInterviewRequest;
import com.interviewhub.mockinterview.dto.response.MockInterviewResponse;
import com.interviewhub.mockinterview.entity.MockInterview;
import com.interviewhub.mockinterview.entity.MockInterviewQuestion;
import com.interviewhub.mockinterview.mapper.MockInterviewMapper;
import com.interviewhub.mockinterview.repository.MockInterviewRepository;
import com.interviewhub.mockinterview.service.MockInterviewService;
import com.interviewhub.question.entity.Question;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class MockInterviewServiceImpl
        implements MockInterviewService {

    private final MockInterviewRepository repository;
    private final CompanyRepository companyRepository;
    private final QuestionCompanyRepository questionCompanyRepository;
    private final MockInterviewMapper mapper;

    @Override
    @Transactional
    public MockInterviewResponse create(
            CreateMockInterviewRequest request) {

        User user = SecurityUtils.getCurrentUser();

        Company company = companyRepository.findById(
                        request.getCompanyId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Company not found"));

        List<QuestionCompany> mappings =
                questionCompanyRepository.findByCompany(company);

        List<Question> questions =
                mappings.stream()
                        .map(QuestionCompany::getQuestion)
                        .filter(q ->
                                q.getDifficulty() ==
                                        Difficulty.valueOf(
                                                request.getDifficulty()))
                        .collect(Collectors.toList());

        if (questions.size() < request.getQuestionCount()) {
            throw new BadRequestException(
                    "Not enough questions available");
        }

        Collections.shuffle(questions);

        List<Question> selected =
                questions.subList(
                        0,
                        request.getQuestionCount());

        MockInterview interview =
                MockInterview.builder()
                        .user(user)
                        .company(company)
                        .difficulty(request.getDifficulty())
                        .totalQuestions(selected.size())
                        .build();

        for (Question question : selected) {

            MockInterviewQuestion interviewQuestion =
                    MockInterviewQuestion.builder()
                            .mockInterview(interview)
                            .question(question)
                            .build();

            interview.getQuestions().add(interviewQuestion);
        }

        repository.save(interview);

        return mapper.toResponse(interview);
    }

    @Override
    public List<MockInterviewResponse> getMyInterviews() {

        User user = SecurityUtils.getCurrentUser();

        return repository.findByUser(user)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public MockInterviewResponse getById(UUID id) {

        User user = SecurityUtils.getCurrentUser();

        MockInterview interview =
                repository.findByIdAndUser(id, user)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Interview not found"));

        return mapper.toResponse(interview);
    }

    @Override
    @Transactional
    public void delete(UUID id) {

        User user = SecurityUtils.getCurrentUser();

        MockInterview interview =
                repository.findByIdAndUser(id, user)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Interview not found"));

        repository.delete(interview);

    }

}
