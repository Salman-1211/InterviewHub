package com.interviewhub.mockinterview.entity;

import com.interviewhub.common.entity.BaseEntity;
import com.interviewhub.question.entity.Question;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "mock_interview_question")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MockInterviewQuestion extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mock_interview_id")
    private MockInterview mockInterview;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id")
    private Question question;
}
