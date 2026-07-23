package com.interviewhub.question.dto.request;

import com.interviewhub.common.enums.Difficulty;
import com.interviewhub.common.enums.Platform;
import com.interviewhub.common.enums.QuestionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateQuestionRequest {

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Slug is required")
    private String slug;

    private String description;

    @NotNull(message = "Difficulty is required")
    private Difficulty difficulty;

    @NotNull(message = "Question type is required")
    private QuestionType questionType;

    @NotNull(message = "Platform is required")
    private Platform platform;

    private String problemUrl;

    private String videoUrl;

    private Boolean premium = false;

}
