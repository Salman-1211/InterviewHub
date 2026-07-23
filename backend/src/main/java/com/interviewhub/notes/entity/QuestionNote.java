package com.interviewhub.notes.entity;

import com.interviewhub.auth.entity.User;
import com.interviewhub.common.entity.BaseEntity;
import com.interviewhub.question.entity.Question;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "question_notes",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"user_id","question_id"}
        )
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionNote extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id")
    private Question question;

    @Column(columnDefinition = "TEXT")
    private String notes;
}