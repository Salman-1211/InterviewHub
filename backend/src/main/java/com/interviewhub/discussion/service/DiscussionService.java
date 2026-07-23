package com.interviewhub.discussion.service;

import com.interviewhub.discussion.dto.request.CreateAnswerRequest;
import com.interviewhub.discussion.dto.request.CreateDiscussionRequest;
import com.interviewhub.discussion.dto.request.VoteRequest;
import com.interviewhub.discussion.dto.response.DiscussionResponse;

import java.util.List;
import java.util.UUID;

public interface DiscussionService {
    DiscussionResponse create(CreateDiscussionRequest request);

    List<DiscussionResponse> getAll();

    DiscussionResponse getById(UUID id);

    DiscussionResponse addAnswer(
            UUID discussionId,
            CreateAnswerRequest request);

    DiscussionResponse vote(
            UUID discussionId,
            VoteRequest request);

    void delete(UUID discussionId);

    List<DiscussionResponse> search(String keyword);
}
