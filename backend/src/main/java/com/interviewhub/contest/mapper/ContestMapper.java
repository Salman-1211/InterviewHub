package com.interviewhub.contest.mapper;

import com.interviewhub.contest.dto.response.ContestQuestionResponse;
import com.interviewhub.contest.dto.response.ContestRegistrationResponse;
import com.interviewhub.contest.dto.response.ContestResponse;
import com.interviewhub.contest.entity.Contest;
import com.interviewhub.contest.entity.ContestQuestion;
import com.interviewhub.contest.entity.ContestRegistration;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ContestMapper {

    public ContestResponse toResponse(
            Contest contest) {

        List<ContestQuestionResponse> questions =
                contest.getQuestions()
                        .stream()
                        .map(this::toQuestionResponse)
                        .toList();

        return ContestResponse.builder()
                .id(contest.getId())
                .title(contest.getTitle())
                .description(contest.getDescription())
                .startTime(contest.getStartTime())
                .endTime(contest.getEndTime())
                .durationMinutes(contest.getDurationMinutes())
                .active(contest.getActive())
                .questions(questions)
                .build();

    }

    private ContestQuestionResponse toQuestionResponse(
            ContestQuestion entity) {

        return ContestQuestionResponse.builder()
                .questionId(entity.getQuestion().getId())
                .title(entity.getQuestion().getTitle())
                .difficulty(entity.getQuestion().getDifficulty().name())
                .build();

    }

    public ContestRegistrationResponse toRegistrationResponse(
            ContestRegistration registration) {

            return ContestRegistrationResponse.builder()
                    .username(registration.getUser().getEmail()) // or getEmail()
                    .score(registration.getScore())
                    .solvedCount(registration.getSolvedCount())
                    .rank(registration.getRank())
                    .build();

    }
}
