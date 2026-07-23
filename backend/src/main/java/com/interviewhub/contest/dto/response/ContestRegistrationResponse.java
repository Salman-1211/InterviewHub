package com.interviewhub.contest.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ContestRegistrationResponse {

    private String username;

    private Integer score;

    private Integer solvedCount;

    private Integer rank;
}
