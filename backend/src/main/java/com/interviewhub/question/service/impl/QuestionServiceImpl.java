package com.interviewhub.question.service.impl;

import com.interviewhub.common.exception.BadRequestException;
import com.interviewhub.question.dto.request.CreateQuestionRequest;
import com.interviewhub.question.dto.request.QuestionSearchRequest;
import com.interviewhub.question.dto.response.QuestionResponse;
import com.interviewhub.question.entity.Question;
import com.interviewhub.question.mapper.QuestionMapper;
import com.interviewhub.question.repository.QuestionRepository;
import com.interviewhub.question.service.QuestionService;
import com.interviewhub.question.specification.QuestionSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class QuestionServiceImpl implements QuestionService {

    private final QuestionRepository questionRepository;
    private final QuestionMapper questionMapper;

    @Override
    public QuestionResponse createQuestion(CreateQuestionRequest request) {

        if (questionRepository.existsBySlug(request.getSlug())) {
            throw new BadRequestException("Question slug already exists.");
        }

        Question question = questionMapper.toEntity(request);

        Question savedQuestion = questionRepository.save(question);

        return questionMapper.toResponse(savedQuestion);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<QuestionResponse> getQuestions(QuestionSearchRequest request) {

        Pageable pageable = PageRequest.of(
                request.getPage(),
                request.getSize(),
                Sort.by(
                        Sort.Direction.fromString(request.getSortDirection()),
                        request.getSortBy()
                )
        );

        Specification<Question> specification =
                QuestionSpecification.hasTitle(request.getSearch())
                        .and(QuestionSpecification.hasDifficulty(request.getDifficulty()))
                        .and(QuestionSpecification.hasQuestionType(request.getQuestionType()))
                        .and(QuestionSpecification.hasPlatform(request.getPlatform()));

        return questionRepository
                .findAll(specification, pageable)
                .map(questionMapper::toResponse);
    }
}
