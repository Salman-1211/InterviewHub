package com.interviewhub.contest.repository;

import com.interviewhub.auth.entity.User;
import com.interviewhub.contest.entity.Contest;
import com.interviewhub.contest.entity.ContestRegistration;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ContestRegistrationRepository
        extends JpaRepository<ContestRegistration, UUID> {

    Optional<ContestRegistration> findByContestAndUser(
            Contest contest,
            User user
    );

    List<ContestRegistration> findByContestOrderByScoreDesc(
            Contest contest
    );

    List<ContestRegistration> findByUser(
            User user
    );
}
