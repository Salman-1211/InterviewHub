package com.interviewhub.contest.controller;

import com.interviewhub.contest.dto.request.AddContestQuestionRequest;
import com.interviewhub.contest.dto.request.CreateContestRequest;
import com.interviewhub.contest.dto.response.ContestRegistrationResponse;
import com.interviewhub.contest.dto.response.ContestResponse;
import com.interviewhub.contest.service.ContestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/contests")
public class ContestController {

    private final ContestService contestService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ContestResponse create(
            @Valid @RequestBody CreateContestRequest request) {

        return contestService.create(request);
    }

    @PostMapping("/{contestId}/questions")
    public ContestResponse addQuestion(
            @PathVariable UUID contestId,
            @Valid @RequestBody AddContestQuestionRequest request) {

        return contestService.addQuestion(contestId, request);
    }

    @PostMapping("/{contestId}/register")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void register(
            @PathVariable UUID contestId) {

        contestService.register(contestId);
    }

    @GetMapping("/upcoming")
    public List<ContestResponse> upcoming() {

        return contestService.upcomingContests();
    }

    @GetMapping("/live")
    public List<ContestResponse> live() {

        return contestService.liveContests();
    }

    @GetMapping("/my")
    public List<ContestResponse> myContests() {

        return contestService.myContests();
    }

    @GetMapping("/{contestId}/leaderboard")
    public List<ContestRegistrationResponse> leaderboard(
            @PathVariable UUID contestId) {

        return contestService.leaderboard(contestId);
    }

    @DeleteMapping("/{contestId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable UUID contestId) {

        contestService.delete(contestId);
    }

}
