package com.interviewhub.topic.repository;

import com.interviewhub.topic.entity.Topic;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface TopicRepository extends JpaRepository<Topic, UUID> {

    Optional<Topic> findByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCase(String name);
}
