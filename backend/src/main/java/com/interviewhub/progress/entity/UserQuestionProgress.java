package com.interviewhub.progress.entity;


import com.interviewhub.auth.entity.User;
import com.interviewhub.common.entity.BaseEntity;
import com.interviewhub.common.enums.QuestionStatus;
import com.interviewhub.question.entity.Question;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "user_question_progress",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {
                                "user_id",
                                "question_id"
                        })
        })
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserQuestionProgress extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id", nullable = false)
    private Question question;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private QuestionStatus status =
            QuestionStatus.NOT_STARTED;

    @Builder.Default
    @Column(nullable = false)
    private Boolean favorite = false;

    @Builder.Default
    @Column(nullable = false)
    private Integer revisionCount = 0;

    private LocalDateTime lastSolvedAt;

}
