package com.interviewhub.topic.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateTopicRequest {
    private String name;

    private String description;
}
