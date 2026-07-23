package com.interviewhub.interviewexperience.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InterviewExperienceResponse {

    private UUID id;

    private UUID companyId;

    private String companyName;

    private UUID userId;

    private String userName;

    private String role;

    private BigDecimal experienceYears;

    private String difficulty;

    private String result;

    private String tips;

    private List<InterviewRoundResponse> rounds;
}
