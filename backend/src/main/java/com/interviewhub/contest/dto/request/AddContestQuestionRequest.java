package com.interviewhub.contest.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class AddContestQuestionRequest {

    @NotNull
    private UUID questionId;

}
