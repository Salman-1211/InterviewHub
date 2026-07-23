package com.interviewhub.progress.repository;

import com.interviewhub.auth.entity.User;
import com.interviewhub.progress.entity.UserQuestionProgress;
import com.interviewhub.question.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserQuestionProgressRepository
        extends JpaRepository<UserQuestionProgress, UUID> {

    Optional<UserQuestionProgress> findByUserAndQuestion(
            User user,
            Question question
    );
    List<UserQuestionProgress> findByUser(User user);
}
