package com.interviewhub.discussion.repository;

import com.interviewhub.auth.entity.User;
import com.interviewhub.discussion.entity.Discussion;
import com.interviewhub.discussion.entity.DiscussionVote;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface DiscussionVoteRepository
        extends JpaRepository<DiscussionVote, UUID> {

    Optional<DiscussionVote> findByDiscussionAndUser(
            Discussion discussion,
            User user
    );
}
