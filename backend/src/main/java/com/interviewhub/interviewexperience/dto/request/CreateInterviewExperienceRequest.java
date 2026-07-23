package com.interviewhub.interviewexperience.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateInterviewExperienceRequest {

    @NotNull
    private UUID companyId;

    @NotBlank
    private String role;

    private BigDecimal experienceYears;

    private String difficulty;

    private String result;

    private String tips;

    @Valid
    private List<CreateInterviewRoundRequest> rounds;
}
