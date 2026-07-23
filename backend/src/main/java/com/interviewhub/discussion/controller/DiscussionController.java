package com.interviewhub.discussion.controller;

import com.interviewhub.discussion.dto.request.CreateAnswerRequest;
import com.interviewhub.discussion.dto.request.CreateDiscussionRequest;
import com.interviewhub.discussion.dto.request.VoteRequest;
import com.interviewhub.discussion.dto.response.DiscussionResponse;
import com.interviewhub.discussion.service.DiscussionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/discussions")
@RequiredArgsConstructor
public class DiscussionController {

    private final DiscussionService discussionService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DiscussionResponse create(
            @Valid @RequestBody CreateDiscussionRequest request) {

        return discussionService.create(request);
    }

    @GetMapping
    public List<DiscussionResponse> getAll() {

        return discussionService.getAll();
    }

    @GetMapping("/{id}")
    public DiscussionResponse getById(
            @PathVariable UUID id) {

        return discussionService.getById(id);
    }

    @PostMapping("/{id}/answers")
    public DiscussionResponse addAnswer(
            @PathVariable UUID id,
            @Valid @RequestBody CreateAnswerRequest request) {

        return discussionService.addAnswer(id, request);
    }

    @PostMapping("/{id}/vote")
    public DiscussionResponse vote(
            @PathVariable UUID id,
            @Valid @RequestBody VoteRequest request) {

        return discussionService.vote(id, request);
    }

    @GetMapping("/search")
    public List<DiscussionResponse> search(
            @RequestParam String keyword) {

        return discussionService.search(keyword);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable UUID id) {

        discussionService.delete(id);
    }
}
