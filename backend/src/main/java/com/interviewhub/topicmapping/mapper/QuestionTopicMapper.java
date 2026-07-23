package com.interviewhub.topicmapping.mapper;

import com.interviewhub.topicmapping.dto.response.QuestionTopicResponse;
import com.interviewhub.topicmapping.entity.QuestionTopic;
import org.springframework.stereotype.Component;

@Component
public class QuestionTopicMapper {

    public QuestionTopicResponse toResponse(
            QuestionTopic entity) {

        return QuestionTopicResponse.builder()
                .id(entity.getId())
                .questionId(entity.getQuestion().getId())
                .topicId(entity.getTopic().getId())
                .topicName(entity.getTopic().getName())
                .build();
    }
}
