package com.interviewhub.mockinterview.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Builder
public class MockInterviewResponse {

    private UUID id;

    private String company;

    private String difficulty;

    private Integer totalQuestions;

    private LocalDateTime createdAt;

    private List<MockInterviewQuestionResponse> questions;
}
