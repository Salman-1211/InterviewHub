package com.interviewhub.topicmapping.dto.request;


import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class AssignTopicRequest {

    @NotNull
    private UUID topicId;
}
