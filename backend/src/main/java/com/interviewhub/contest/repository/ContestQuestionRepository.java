package com.interviewhub.contest.repository;

import com.interviewhub.contest.entity.Contest;
import com.interviewhub.contest.entity.ContestQuestion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ContestQuestionRepository
        extends JpaRepository<ContestQuestion, UUID> {

    List<ContestQuestion> findByContest(
            Contest contest
    );
}
