package com.interviewhub.notes.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QuestionNoteRequest {

    @NotBlank
    private String notes;
}
