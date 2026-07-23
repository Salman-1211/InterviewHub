package com.interviewhub.discussion.repository;

import com.interviewhub.discussion.entity.Discussion;
import com.interviewhub.discussion.entity.DiscussionAnswer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface DiscussionAnswerRepository extends JpaRepository<DiscussionAnswer, UUID> {
    List<DiscussionAnswer> findByDiscussion(Discussion discussion);

}
