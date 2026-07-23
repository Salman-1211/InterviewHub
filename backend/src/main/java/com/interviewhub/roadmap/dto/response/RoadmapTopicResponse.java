package com.interviewhub.roadmap.dto.response;

import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoadmapTopicResponse {

    private UUID id;

    private String topicName;

    private String description;

    private Boolean completed;

    private Integer completionPercentage;

    private LocalDate targetDate;
}
