package com.interviewhub.discussion.repository;

import com.interviewhub.discussion.entity.Discussion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface DiscussionRepository extends JpaRepository<Discussion, UUID> {
    List<Discussion> findByUser_Id(UUID userId);

    List<Discussion> findByTitleContainingIgnoreCase(String keyword);

    List<Discussion> findByTagsContainingIgnoreCase(String tag);
}
