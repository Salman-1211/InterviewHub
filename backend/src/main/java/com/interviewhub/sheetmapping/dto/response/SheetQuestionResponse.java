package com.interviewhub.sheetmapping.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class SheetQuestionResponse {

    private UUID id;

    private UUID sheetId;

    private UUID questionId;

    private String questionTitle;

    private Integer sequenceNumber;
}
