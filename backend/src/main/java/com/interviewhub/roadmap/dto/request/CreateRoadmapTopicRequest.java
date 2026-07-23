package com.interviewhub.roadmap.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateRoadmapTopicRequest {

    @NotBlank
    private String topicName;

    private String description;

    private LocalDate targetDate;
}
