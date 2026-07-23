package com.interviewhub.mockinterview.mapper;

import com.interviewhub.mockinterview.dto.response.MockInterviewQuestionResponse;
import com.interviewhub.mockinterview.dto.response.MockInterviewResponse;
import com.interviewhub.mockinterview.entity.MockInterview;
import com.interviewhub.mockinterview.entity.MockInterviewQuestion;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MockInterviewMapper {

    public MockInterviewResponse toResponse(
            MockInterview interview
    ) {

        List<MockInterviewQuestionResponse> questions =
                interview.getQuestions()
                        .stream()
                        .map(this::toQuestionResponse)
                        .toList();

        return MockInterviewResponse.builder()
                .id(interview.getId())
                .company(interview.getCompany().getName())
                .difficulty(interview.getDifficulty())
                .totalQuestions(interview.getTotalQuestions())
                .createdAt(interview.getCreatedAt())
                .questions(questions)
                .build();
    }

    private MockInterviewQuestionResponse toQuestionResponse(
            MockInterviewQuestion entity
    ) {

        return MockInterviewQuestionResponse.builder()
                .questionId(entity.getQuestion().getId())
                .title(entity.getQuestion().getTitle())
                .difficulty(entity.getQuestion().getDifficulty().name())
                .build();

    }

}
