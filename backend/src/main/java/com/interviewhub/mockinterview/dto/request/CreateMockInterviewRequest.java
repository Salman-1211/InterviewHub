package com.interviewhub.mockinterview.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class CreateMockInterviewRequest {

    @NotNull
    private UUID companyId;

    @NotNull
    private String difficulty;

    @NotNull
    @Min(1)
    @Max(20)
    private Integer questionCount;
}
