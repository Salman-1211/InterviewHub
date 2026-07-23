package com.interviewhub.revision.repository;

import com.interviewhub.auth.entity.User;
import com.interviewhub.question.entity.Question;
import com.interviewhub.revision.entity.RevisionSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RevisionScheduleRepository
        extends JpaRepository<RevisionSchedule, UUID> {

    List<RevisionSchedule>
    findByUserAndCompletedFalseAndNextRevisionDateLessThanEqual(
            User user,
            LocalDate date
    );

    Optional<RevisionSchedule>
    findByIdAndUser(
            UUID id,
            User user
    );

    Optional<RevisionSchedule>
    findByUserAndQuestionAndRevisionNumber(
            User user,
            Question question,
            Integer revisionNumber
    );
}
