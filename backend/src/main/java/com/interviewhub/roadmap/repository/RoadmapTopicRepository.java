package com.interviewhub.roadmap.repository;

import com.interviewhub.roadmap.entity.LearningRoadmap;
import com.interviewhub.roadmap.entity.RoadmapTopic;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface RoadmapTopicRepository extends JpaRepository<RoadmapTopic, UUID> {
    List<RoadmapTopic> findByRoadmap(
            LearningRoadmap roadmap
    );

    long countByRoadmap(LearningRoadmap roadmap);

    long countByRoadmapAndCompletedTrue(
            LearningRoadmap roadmap
    );
}
