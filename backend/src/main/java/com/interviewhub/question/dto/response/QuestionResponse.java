package com.interviewhub.question.dto.response;


import com.interviewhub.common.enums.Difficulty;
import com.interviewhub.common.enums.Platform;
import com.interviewhub.common.enums.QuestionType;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class QuestionResponse {

    private UUID id;

    private String title;

    private String slug;

    private String description;

    private Difficulty difficulty;

    private QuestionType questionType;

    private Platform platform;

    private String problemUrl;

    private String videoUrl;

    private Boolean premium;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
