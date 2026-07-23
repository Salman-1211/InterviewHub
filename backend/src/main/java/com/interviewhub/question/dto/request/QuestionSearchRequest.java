package com.interviewhub.question.dto.request;

import com.interviewhub.common.enums.Difficulty;
import com.interviewhub.common.enums.Platform;
import com.interviewhub.common.enums.QuestionType;
import lombok.Data;

@Data
public class QuestionSearchRequest {

    private String search;

    private Difficulty difficulty;

    private QuestionType questionType;

    private Platform platform;

    private Integer page = 0;

    private Integer size = 10;

    private String sortBy = "createdAt";

    private String sortDirection = "DESC";
}
