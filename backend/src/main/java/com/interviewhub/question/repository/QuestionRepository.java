package com.interviewhub.question.repository;

import com.interviewhub.question.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;
import java.util.UUID;

public interface QuestionRepository
        extends JpaRepository<Question, UUID>,
        JpaSpecificationExecutor<Question> {

    boolean existsBySlug(String slug);

    Optional<Question> findBySlug(String slug);

}
