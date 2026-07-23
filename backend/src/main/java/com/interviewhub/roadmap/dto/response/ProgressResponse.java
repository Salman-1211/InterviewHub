package com.interviewhub.roadmap.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProgressResponse {

    private Integer totalTopics;

    private Integer completedTopics;

    private Integer overallProgress;
}
