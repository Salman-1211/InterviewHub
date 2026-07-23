package com.interviewhub.topicmapping.entity;

import com.interviewhub.common.entity.BaseEntity;
import com.interviewhub.question.entity.Question;
import com.interviewhub.topic.entity.Topic;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "question_topic",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"question_id","topic_id"}
        )
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionTopic extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="question_id")
    private Question question;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="topic_id")
    private Topic topic;
}
