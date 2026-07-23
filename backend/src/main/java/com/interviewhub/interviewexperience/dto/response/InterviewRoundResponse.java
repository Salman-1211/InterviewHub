package com.interviewhub.interviewexperience.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InterviewRoundResponse {

    private String roundName;

    private String description;

    private Integer durationMinutes;
}
