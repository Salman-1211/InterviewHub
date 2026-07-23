package com.interviewhub.sheetmapping.service.impl;

import com.interviewhub.common.exception.BadRequestException;
import com.interviewhub.common.exception.ResourceNotFoundException;
import com.interviewhub.question.entity.Question;
import com.interviewhub.question.repository.QuestionRepository;
import com.interviewhub.sheet.entity.Sheet;
import com.interviewhub.sheet.repository.SheetRepository;
import com.interviewhub.sheetmapping.dto.request.AssignQuestionRequest;
import com.interviewhub.sheetmapping.dto.response.SheetQuestionResponse;
import com.interviewhub.sheetmapping.entity.SheetQuestion;
import com.interviewhub.sheetmapping.mapper.SheetQuestionMapper;
import com.interviewhub.sheetmapping.repository.SheetQuestionRepository;
import com.interviewhub.sheetmapping.service.SheetQuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class SheetQuestionServiceImpl
        implements SheetQuestionService {

    private final SheetRepository sheetRepository;
    private final QuestionRepository questionRepository;
    private final SheetQuestionRepository repository;
    private final SheetQuestionMapper mapper;

    @Override
    public SheetQuestionResponse assignQuestion(
            UUID sheetId,
            AssignQuestionRequest request) {

        Sheet sheet = sheetRepository.findById(sheetId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Sheet not found."));

        Question question = questionRepository.findById(request.getQuestionId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Question not found."));

        repository.findBySheetAndQuestion(sheet, question)
                .ifPresent(sq -> {
                    throw new BadRequestException("Question already assigned.");
                });

        SheetQuestion entity = SheetQuestion.builder()
                .sheet(sheet)
                .question(question)
                .sequenceNumber(request.getSequenceNumber())
                .build();

        return mapper.toResponse(repository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public List<SheetQuestionResponse> getQuestions(UUID sheetId) {

        return repository.findBySheet_IdOrderBySequenceNumber(sheetId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public void removeQuestion(
            UUID sheetId,
            UUID questionId) {

        Sheet sheet = sheetRepository.findById(sheetId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Sheet not found."));

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Question not found."));

        repository.deleteBySheetAndQuestion(sheet, question);
    }
}
