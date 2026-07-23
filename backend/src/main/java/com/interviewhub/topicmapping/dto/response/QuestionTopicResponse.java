package com.interviewhub.topicmapping.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class QuestionTopicResponse {

    private UUID id;

    private UUID questionId;

    private UUID topicId;

    private String topicName;
}
