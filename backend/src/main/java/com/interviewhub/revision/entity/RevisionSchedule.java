package com.interviewhub.revision.entity;

import com.interviewhub.auth.entity.User;
import com.interviewhub.common.entity.BaseEntity;
import com.interviewhub.question.entity.Question;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(
        name = "revision_schedule",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {
                        "user_id",
                        "question_id",
                        "revision_number"
                }
        )
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RevisionSchedule extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id")
    private Question question;

    private Integer revisionNumber;

    private LocalDate nextRevisionDate;

    private Boolean completed;

}
