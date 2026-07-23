package com.interviewhub.roadmap.service.impl;

import com.interviewhub.auth.entity.User;
import com.interviewhub.auth.security.SecurityUtils;
import com.interviewhub.roadmap.dto.request.CreateLearningRoadmapRequest;
import com.interviewhub.roadmap.dto.request.CreateRoadmapTopicRequest;
import com.interviewhub.roadmap.dto.request.UpdateRoadmapTopicRequest;
import com.interviewhub.roadmap.dto.response.LearningRoadmapResponse;
import com.interviewhub.roadmap.dto.response.ProgressResponse;
import com.interviewhub.roadmap.entity.LearningRoadmap;
import com.interviewhub.roadmap.entity.RoadmapTopic;
import com.interviewhub.roadmap.mapper.LearningRoadmapMapper;
import com.interviewhub.roadmap.repository.LearningRoadmapRepository;
import com.interviewhub.roadmap.repository.RoadmapTopicRepository;
import com.interviewhub.roadmap.service.LearningRoadmapService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class LearningRoadmapServiceImpl
        implements LearningRoadmapService {

    private final LearningRoadmapRepository roadmapRepository;
    private final RoadmapTopicRepository topicRepository;
    private final LearningRoadmapMapper mapper;

    @Override
    public LearningRoadmapResponse create(
            CreateLearningRoadmapRequest request) {

        User currentUser = SecurityUtils.getCurrentUser();

        LearningRoadmap roadmap = LearningRoadmap.builder()
                .user(currentUser)
                .title(request.getTitle())
                .description(request.getDescription())
                .targetDate(request.getTargetDate())
                .build();

        if (request.getTopics() != null) {

            request.getTopics().forEach(topicRequest -> {

                RoadmapTopic topic = RoadmapTopic.builder()
                        .roadmap(roadmap)
                        .topicName(topicRequest.getTopicName())
                        .description(topicRequest.getDescription())
                        .targetDate(topicRequest.getTargetDate())
                        .build();

                roadmap.getTopics().add(topic);
            });
        }

        roadmapRepository.save(roadmap);

        return mapper.toResponse(roadmap,
                calculateProgress(roadmap));
    }

    @Override
    @Transactional(readOnly = true)
    public List<LearningRoadmapResponse> getMyRoadmaps() {

        User currentUser = SecurityUtils.getCurrentUser();

        return roadmapRepository.findByUser_Id(currentUser.getId())
                .stream()
                .map(r -> mapper.toResponse(r,
                        calculateProgress(r)))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public LearningRoadmapResponse getById(UUID roadmapId) {

        LearningRoadmap roadmap =
                findOwnedRoadmap(roadmapId);

        return mapper.toResponse(
                roadmap,
                calculateProgress(roadmap));
    }

    @Override
    public LearningRoadmapResponse addTopic(
            UUID roadmapId,
            CreateRoadmapTopicRequest request) {

        LearningRoadmap roadmap =
                findOwnedRoadmap(roadmapId);

        RoadmapTopic topic = RoadmapTopic.builder()
                .roadmap(roadmap)
                .topicName(request.getTopicName())
                .description(request.getDescription())
                .targetDate(request.getTargetDate())
                .build();

        roadmap.getTopics().add(topic);

        roadmapRepository.save(roadmap);

        return mapper.toResponse(
                roadmap,
                calculateProgress(roadmap));
    }

    @Override
    public LearningRoadmapResponse updateTopic(
            UUID topicId,
            UpdateRoadmapTopicRequest request) {

        RoadmapTopic topic = topicRepository.findById(topicId)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Topic not found"));

        LearningRoadmap roadmap =
                findOwnedRoadmap(topic.getRoadmap().getId());

        if (request.getDescription() != null)
            topic.setDescription(request.getDescription());

        if (request.getCompleted() != null)
            topic.setCompleted(request.getCompleted());

        if (request.getCompletionPercentage() != null)
            topic.setCompletionPercentage(
                    request.getCompletionPercentage());

        updateRoadmapStatus(roadmap);

        return mapper.toResponse(
                roadmap,
                calculateProgress(roadmap));
    }

    @Override
    @Transactional(readOnly = true)
    public ProgressResponse getProgress(UUID roadmapId) {

        LearningRoadmap roadmap =
                findOwnedRoadmap(roadmapId);

        long total =
                topicRepository.countByRoadmap(roadmap);

        long completed =
                topicRepository.countByRoadmapAndCompletedTrue(roadmap);

        int progress = calculateProgress(roadmap);

        return ProgressResponse.builder()
                .totalTopics((int) total)
                .completedTopics((int) completed)
                .overallProgress(progress)
                .build();
    }

    @Override
    public void delete(UUID roadmapId) {

        LearningRoadmap roadmap =
                findOwnedRoadmap(roadmapId);

        roadmapRepository.delete(roadmap);
    }

    private LearningRoadmap findOwnedRoadmap(UUID roadmapId) {

        User currentUser = SecurityUtils.getCurrentUser();

        LearningRoadmap roadmap =
                roadmapRepository.findById(roadmapId)
                        .orElseThrow(() ->
                                new EntityNotFoundException(
                                        "Roadmap not found"));

        if (!roadmap.getUser().getId()
                .equals(currentUser.getId())) {

            throw new IllegalStateException(
                    "You can access only your own roadmap.");
        }

        return roadmap;
    }

    private int calculateProgress(
            LearningRoadmap roadmap) {

        long total =
                topicRepository.countByRoadmap(roadmap);

        long completed =
                topicRepository.countByRoadmapAndCompletedTrue(roadmap);

        if (total == 0)
            return 0;

        return (int) ((completed * 100) / total);
    }

    private void updateRoadmapStatus(
            LearningRoadmap roadmap) {

        long total =
                topicRepository.countByRoadmap(roadmap);

        long completed =
                topicRepository.countByRoadmapAndCompletedTrue(roadmap);

        roadmap.setCompleted(
                total > 0 && total == completed);
    }
}
