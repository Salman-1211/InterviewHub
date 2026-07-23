package com.interviewhub.revision.service.impl;

import com.interviewhub.auth.entity.User;
import com.interviewhub.auth.security.SecurityUtils;
import com.interviewhub.common.exception.BadRequestException;
import com.interviewhub.common.exception.ResourceNotFoundException;
import com.interviewhub.question.entity.Question;
import com.interviewhub.question.repository.QuestionRepository;
import com.interviewhub.revision.dto.response.RevisionScheduleResponse;
import com.interviewhub.revision.entity.RevisionSchedule;
import com.interviewhub.revision.mapper.RevisionScheduleMapper;
import com.interviewhub.revision.repository.RevisionScheduleRepository;
import com.interviewhub.revision.service.RevisionScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class RevisionScheduleServiceImpl
        implements RevisionScheduleService {

    private final RevisionScheduleRepository repository;
    private final QuestionRepository questionRepository;
    private final RevisionScheduleMapper mapper;

    @Override
    @Transactional
    public RevisionScheduleResponse schedule(UUID questionId) {

        User user = SecurityUtils.getCurrentUser();

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Question not found"));

        repository.findByUserAndQuestionAndRevisionNumber(
                user,
                question,
                1
        ).ifPresent(r -> {
            throw new BadRequestException(
                    "Revision already scheduled");
        });

        RevisionSchedule revision =
                RevisionSchedule.builder()
                        .user(user)
                        .question(question)
                        .revisionNumber(1)
                        .nextRevisionDate(LocalDate.now().plusDays(1))
                        .completed(false)
                        .build();

        repository.save(revision);

        return mapper.toResponse(revision);

    }

    @Override
    public List<RevisionScheduleResponse> todayRevisions() {

        User user = SecurityUtils.getCurrentUser();

        return repository
                .findByUserAndCompletedFalseAndNextRevisionDateLessThanEqual(
                        user,
                        LocalDate.now())
                .stream()
                .map(mapper::toResponse)
                .toList();

    }

    @Override
    @Transactional
    public RevisionScheduleResponse complete(UUID revisionId) {

        User user = SecurityUtils.getCurrentUser();

        RevisionSchedule revision =
                repository.findByIdAndUser(
                                revisionId,
                                user)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Revision not found"));

        revision.setCompleted(true);

        repository.save(revision);

        if (revision.getRevisionNumber() < 5) {

            RevisionSchedule nextRevision =
                    RevisionSchedule.builder()
                            .user(user)
                            .question(revision.getQuestion())
                            .revisionNumber(
                                    revision.getRevisionNumber() + 1)
                            .nextRevisionDate(
                                    LocalDate.now().plusDays(
                                            getRevisionDays(
                                                    revision.getRevisionNumber() + 1
                                            )))
                            .completed(false)
                            .build();

            repository.save(nextRevision);
        }

        return mapper.toResponse(revision);

    }

    private int getRevisionDays(int revisionNumber) {

        return switch (revisionNumber) {

            case 1 -> 1;

            case 2 -> 3;

            case 3 -> 7;

            case 4 -> 15;

            case 5 -> 30;

            default -> 30;

        };

    }

}
