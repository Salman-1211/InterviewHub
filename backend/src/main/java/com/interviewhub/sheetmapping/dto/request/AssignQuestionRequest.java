package com.interviewhub.sheetmapping.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class AssignQuestionRequest {

    @NotNull
    private UUID questionId;

    private Integer sequenceNumber;
}
