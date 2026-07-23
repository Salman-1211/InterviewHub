package com.interviewhub.interviewexperience.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateInterviewRoundRequest {

    @NotBlank
    private String roundName;

    private String description;

    private Integer durationMinutes;
}
