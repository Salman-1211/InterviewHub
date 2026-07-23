package com.interviewhub.roadmap.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateLearningRoadmapRequest {

    @NotBlank
    private String title;

    private String description;

    private LocalDate targetDate;

    @Valid
    private List<CreateRoadmapTopicRequest> topics;
}
