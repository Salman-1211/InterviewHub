package com.interviewhub.progress.dto.request;

import com.interviewhub.common.enums.QuestionStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateProgressRequest {

    @NotNull
    private QuestionStatus status;

}
