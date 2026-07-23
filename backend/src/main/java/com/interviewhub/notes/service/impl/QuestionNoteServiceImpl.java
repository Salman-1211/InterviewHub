package com.interviewhub.notes.service.impl;

import com.interviewhub.auth.entity.User;
import com.interviewhub.auth.security.SecurityUtils;
import com.interviewhub.common.exception.ResourceNotFoundException;
import com.interviewhub.notes.dto.request.QuestionNoteRequest;
import com.interviewhub.notes.dto.response.QuestionNoteResponse;
import com.interviewhub.notes.entity.QuestionNote;
import com.interviewhub.notes.mapper.QuestionNoteMapper;
import com.interviewhub.notes.repository.QuestionNoteRepository;
import com.interviewhub.notes.service.QuestionNoteService;
import com.interviewhub.question.entity.Question;
import com.interviewhub.question.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class QuestionNoteServiceImpl
        implements QuestionNoteService {

    private final QuestionRepository questionRepository;
    private final QuestionNoteRepository repository;
    private final QuestionNoteMapper mapper;

    @Override
    @Transactional
    public QuestionNoteResponse save(
            UUID questionId,
            QuestionNoteRequest request
    ) {

        User user = SecurityUtils.getCurrentUser();

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Question not found"));

        QuestionNote note =
                repository.findByUserAndQuestion(user, question)
                        .orElseGet(() -> QuestionNote.builder()
                                .user(user)
                                .question(question)
                                .build());

        note.setNotes(request.getNotes());

        repository.save(note);

        return mapper.toResponse(note);

    }

    @Override
    public QuestionNoteResponse get(UUID questionId) {

        User user = SecurityUtils.getCurrentUser();

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Question not found"));

        QuestionNote note =
                repository.findByUserAndQuestion(user, question)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Notes not found"));

        return mapper.toResponse(note);

    }

    @Override
    @Transactional
    public void delete(UUID questionId) {

        User user = SecurityUtils.getCurrentUser();

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Question not found"));

        QuestionNote note =
                repository.findByUserAndQuestion(user, question)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Notes not found"));

        repository.delete(note);

    }
}
