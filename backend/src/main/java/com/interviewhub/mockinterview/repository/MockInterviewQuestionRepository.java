package com.interviewhub.mockinterview.repository;

import com.interviewhub.mockinterview.entity.MockInterview;
import com.interviewhub.mockinterview.entity.MockInterviewQuestion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface MockInterviewQuestionRepository
        extends JpaRepository<MockInterviewQuestion, UUID> {

    List<MockInterviewQuestion> findByMockInterview(
            MockInterview mockInterview
    );
}
