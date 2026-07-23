package com.interviewhub.topic.mapper;

import com.interviewhub.topic.dto.response.TopicResponse;
import com.interviewhub.topic.entity.Topic;
import org.springframework.stereotype.Component;

@Component
public class TopicMapper {
    public TopicResponse toResponse(Topic topic) {

        return TopicResponse.builder()
                .id(topic.getId())
                .name(topic.getName())
                .description(topic.getDescription())
                .createdAt(topic.getCreatedAt())
                .updatedAt(topic.getUpdatedAt())
                .build();
    }
}
