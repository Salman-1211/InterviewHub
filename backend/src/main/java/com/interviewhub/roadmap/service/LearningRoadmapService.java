package com.interviewhub.roadmap.service;

import com.interviewhub.roadmap.dto.request.CreateLearningRoadmapRequest;
import com.interviewhub.roadmap.dto.request.CreateRoadmapTopicRequest;
import com.interviewhub.roadmap.dto.request.UpdateRoadmapTopicRequest;
import com.interviewhub.roadmap.dto.response.LearningRoadmapResponse;
import com.interviewhub.roadmap.dto.response.ProgressResponse;

import java.util.List;
import java.util.UUID;

public interface LearningRoadmapService {
    LearningRoadmapResponse create(
            CreateLearningRoadmapRequest request);

    List<LearningRoadmapResponse> getMyRoadmaps();

    LearningRoadmapResponse getById(UUID roadmapId);

    LearningRoadmapResponse addTopic(
            UUID roadmapId,
            CreateRoadmapTopicRequest request);

    LearningRoadmapResponse updateTopic(
            UUID topicId,
            UpdateRoadmapTopicRequest request);

    ProgressResponse getProgress(UUID roadmapId);

    void delete(UUID roadmapId);
}
