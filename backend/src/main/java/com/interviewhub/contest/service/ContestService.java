package com.interviewhub.contest.service;

import com.interviewhub.contest.dto.request.AddContestQuestionRequest;
import com.interviewhub.contest.dto.request.CreateContestRequest;
import com.interviewhub.contest.dto.response.ContestRegistrationResponse;
import com.interviewhub.contest.dto.response.ContestResponse;

import java.util.List;
import java.util.UUID;

public interface ContestService {

    ContestResponse create(CreateContestRequest request);

    ContestResponse addQuestion(
            UUID contestId,
            AddContestQuestionRequest request);

    void register(UUID contestId);

    List<ContestResponse> upcomingContests();

    List<ContestResponse> liveContests();

    List<ContestResponse> myContests();

    List<ContestRegistrationResponse> leaderboard(
            UUID contestId);

    void delete(UUID contestId);

}
