package com.interviewhub.roadmap.dto.response;

import lombok.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LearningRoadmapResponse {

    private UUID id;

    private UUID userId;

    private String userName;

    private String title;

    private String description;

    private LocalDate targetDate;

    private Boolean completed;

    private Integer overallProgress;

    private List<RoadmapTopicResponse> topics;
}
