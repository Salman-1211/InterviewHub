package com.interviewhub.roadmap.repository;

import com.interviewhub.roadmap.entity.LearningRoadmap;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface LearningRoadmapRepository extends JpaRepository<LearningRoadmap, UUID> {
    List<LearningRoadmap> findByUser_Id(UUID userId);
}
