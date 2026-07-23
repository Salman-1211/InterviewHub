package com.interviewhub.contest.entity;

import com.interviewhub.common.entity.BaseEntity;
import com.interviewhub.question.entity.Question;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "contest_questions")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContestQuestion extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contest_id")
    private Contest contest;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id")
    private Question question;
}
