package com.interviewhub.mockinterview.repository;

import com.interviewhub.auth.entity.User;
import com.interviewhub.mockinterview.entity.MockInterview;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MockInterviewRepository
        extends JpaRepository<MockInterview, UUID> {

    List<MockInterview> findByUser(User user);

    Optional<MockInterview> findByIdAndUser(
            UUID id,
            User user
    );
}
