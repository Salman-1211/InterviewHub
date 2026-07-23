package com.interviewhub.topicmapping.service;

import com.interviewhub.topicmapping.dto.request.AssignTopicRequest;
import com.interviewhub.topicmapping.dto.response.QuestionTopicResponse;

import java.util.List;
import java.util.UUID;

public interface QuestionTopicService {

    QuestionTopicResponse assignTopic(
            UUID questionId,
            AssignTopicRequest request);

    List<QuestionTopicResponse> getTopics(
            UUID questionId);

    void removeTopic(
            UUID questionId,
            UUID topicId);
}
