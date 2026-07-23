package com.interviewhub.roadmap.dto.request;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateRoadmapTopicRequest {

    private Boolean completed;

    private Integer completionPercentage;

    private String description;
}
