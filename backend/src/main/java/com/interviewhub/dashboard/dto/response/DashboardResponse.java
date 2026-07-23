package com.interviewhub.dashboard.dto.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class DashboardResponse {

    private long totalQuestions;

    private long solvedQuestions;

    private long attemptedQuestions;

    private long favoriteQuestions;

    private long easySolved;

    private long mediumSolved;

    private long hardSolved;
}
