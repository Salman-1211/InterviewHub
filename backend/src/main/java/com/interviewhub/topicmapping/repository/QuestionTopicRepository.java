package com.interviewhub.topicmapping.repository;

import com.interviewhub.question.entity.Question;
import com.interviewhub.topic.entity.Topic;
import com.interviewhub.topicmapping.entity.QuestionTopic;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface QuestionTopicRepository
        extends JpaRepository<QuestionTopic, UUID> {

    List<QuestionTopic> findByQuestion_Id(UUID questionId);

    List<QuestionTopic> findByTopic(Topic topic);

    Optional<QuestionTopic> findByQuestionAndTopic(
            Question question,
            Topic topic
    );

    void deleteByQuestionAndTopic(
            Question question,
            Topic topic
    );
}
