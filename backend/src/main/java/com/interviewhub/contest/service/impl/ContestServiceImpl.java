package com.interviewhub.contest.service.impl;

import com.interviewhub.auth.entity.User;
import com.interviewhub.auth.security.SecurityUtils;
import com.interviewhub.common.exception.BadRequestException;
import com.interviewhub.common.exception.ResourceNotFoundException;
import com.interviewhub.contest.dto.request.AddContestQuestionRequest;
import com.interviewhub.contest.dto.request.CreateContestRequest;
import com.interviewhub.contest.dto.response.ContestRegistrationResponse;
import com.interviewhub.contest.dto.response.ContestResponse;
import com.interviewhub.contest.entity.Contest;
import com.interviewhub.contest.entity.ContestQuestion;
import com.interviewhub.contest.entity.ContestRegistration;
import com.interviewhub.contest.mapper.ContestMapper;
import com.interviewhub.contest.repository.ContestQuestionRepository;
import com.interviewhub.contest.repository.ContestRegistrationRepository;
import com.interviewhub.contest.repository.ContestRepository;
import com.interviewhub.contest.service.ContestService;
import com.interviewhub.question.entity.Question;
import com.interviewhub.question.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class ContestServiceImpl implements ContestService {

    private final ContestRepository contestRepository;
    private final ContestQuestionRepository contestQuestionRepository;
    private final ContestRegistrationRepository registrationRepository;
    private final QuestionRepository questionRepository;
    private final ContestMapper mapper;

    @Override
    @Transactional
    public ContestResponse create(CreateContestRequest request) {

        Contest contest = Contest.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .startTime(request.getStartTime())
                .durationMinutes(request.getDurationMinutes())
                .endTime(
                        request.getStartTime()
                                .plusMinutes(request.getDurationMinutes())
                )
                .active(true)
                .build();

        contestRepository.save(contest);

        return mapper.toResponse(contest);
    }


    @Override
    @Transactional
    public ContestResponse addQuestion(
            UUID contestId,
            AddContestQuestionRequest request) {

        Contest contest = contestRepository.findById(contestId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Contest not found"));

        Question question = questionRepository.findById(request.getQuestionId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Question not found"));

        ContestQuestion contestQuestion = ContestQuestion.builder()
                .contest(contest)
                .question(question)
                .build();

        contest.getQuestions().add(contestQuestion);

        contestRepository.save(contest);

        return mapper.toResponse(contest);
    }


    @Override
    @Transactional
    public void register(UUID contestId) {

        User user = SecurityUtils.getCurrentUser();

        Contest contest = contestRepository.findById(contestId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Contest not found"));

        registrationRepository.findByContestAndUser(contest, user)
                .ifPresent(r -> {
                    throw new BadRequestException(
                            "Already registered");
                });

        ContestRegistration registration =
                ContestRegistration.builder()
                        .contest(contest)
                        .user(user)
                        .score(0)
                        .solvedCount(0)
                        .rank(0)
                        .build();

        registrationRepository.save(registration);
    }

    @Override
    public List<ContestResponse> upcomingContests() {

        return contestRepository
                .findByStartTimeAfter(LocalDateTime.now())
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public List<ContestResponse> liveContests() {

        return contestRepository
                .findByStartTimeBeforeAndEndTimeAfter(
                        LocalDateTime.now(),
                        LocalDateTime.now()
                )
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public List<ContestResponse> myContests() {

        User user = SecurityUtils.getCurrentUser();

        return registrationRepository
                .findByUser(user)
                .stream()
                .map(ContestRegistration::getContest)
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public List<ContestRegistrationResponse> leaderboard(
            UUID contestId) {

        Contest contest = contestRepository.findById(contestId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Contest not found"));

        List<ContestRegistration> registrations =
                registrationRepository
                        .findByContestOrderByScoreDesc(contest);

        int rank = 1;

        for (ContestRegistration registration : registrations) {
            registration.setRank(rank++);
        }

        registrationRepository.saveAll(registrations);

        return registrations.stream()
                .map(mapper::toRegistrationResponse)
                .toList();
    }

    @Override
    @Transactional
    public void delete(UUID contestId) {

        Contest contest = contestRepository.findById(contestId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Contest not found"));

        contestRepository.delete(contest);
    }

}
