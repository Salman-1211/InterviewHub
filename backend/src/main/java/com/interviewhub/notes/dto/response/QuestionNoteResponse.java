package com.interviewhub.notes.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Builder
public class QuestionNoteResponse {

    private UUID questionId;

    private String notes;
}
