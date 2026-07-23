package com.interviewhub.progress.dto.response;


import com.interviewhub.common.enums.QuestionStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class UserQuestionProgressResponse {

    private UUID id;

    private UUID questionId;

    private QuestionStatus status;

    private Boolean favorite;

    private Integer revisionCount;

    private LocalDateTime lastSolvedAt;
}
