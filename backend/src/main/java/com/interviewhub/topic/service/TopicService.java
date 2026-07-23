package com.interviewhub.topic.service;

import com.interviewhub.topic.dto.request.CreateTopicRequest;
import com.interviewhub.topic.dto.request.UpdateTopicRequest;
import com.interviewhub.topic.dto.response.TopicResponse;

import java.util.List;
import java.util.UUID;

public interface TopicService {
    TopicResponse create(CreateTopicRequest request);

    List<TopicResponse> getAll();

    TopicResponse update(UUID id, UpdateTopicRequest request);

    void delete(UUID id);
}
