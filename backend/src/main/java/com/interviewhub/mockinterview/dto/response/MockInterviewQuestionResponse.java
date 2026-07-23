package com.interviewhub.mockinterview.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Builder
public class MockInterviewQuestionResponse {

    private UUID questionId;

    private String title;

    private String difficulty;
}
