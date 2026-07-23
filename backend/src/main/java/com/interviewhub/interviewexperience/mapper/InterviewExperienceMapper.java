package com.interviewhub.interviewexperience.mapper;

import com.interviewhub.auth.entity.User;

import com.interviewhub.interviewexperience.dto.response.InterviewExperienceResponse;
import com.interviewhub.interviewexperience.dto.response.InterviewRoundResponse;
import com.interviewhub.interviewexperience.entity.InterviewExperience;
import org.springframework.stereotype.Component;
import com.interviewhub.interviewexperience.entity.InterviewRound;
import java.util.stream.Collectors;

@Component
public class InterviewExperienceMapper {

    public InterviewExperienceResponse toResponse(
            InterviewExperience experience) {

        User user = experience.getUser();

        return InterviewExperienceResponse.builder()
                .id(experience.getId())
                .companyId(experience.getCompany().getId())
                .companyName(experience.getCompany().getName())
                .userId(user.getId())
                .userName(user.getFirstName() + " " + user.getLastName())
                .role(experience.getRole())
                .experienceYears(experience.getExperienceYears())
                .difficulty(experience.getDifficulty())
                .result(experience.getResult())
                .tips(experience.getTips())
                .rounds(
                        experience.getRounds()
                                .stream()
                                .map(this::toRoundResponse)
                                .collect(Collectors.toList())
                )
                .build();
    }

    private InterviewRoundResponse toRoundResponse(
            InterviewRound round) {

        return InterviewRoundResponse.builder()
                .roundName(round.getRoundName())
                .description(round.getDescription())
                .durationMinutes(round.getDurationMinutes())
                .build();
    }
}
