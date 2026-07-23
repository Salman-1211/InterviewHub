package com.interviewhub.notes.repository;

import com.interviewhub.auth.entity.User;
import com.interviewhub.notes.entity.QuestionNote;
import com.interviewhub.question.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface QuestionNoteRepository
        extends JpaRepository<QuestionNote, UUID> {

    Optional<QuestionNote> findByUserAndQuestion(
            User user,
            Question question);

    List<QuestionNote> findByUser(User user);
}