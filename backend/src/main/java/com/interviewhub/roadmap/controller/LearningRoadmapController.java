package com.interviewhub.roadmap.controller;

import com.interviewhub.roadmap.dto.request.CreateLearningRoadmapRequest;
import com.interviewhub.roadmap.dto.request.CreateRoadmapTopicRequest;
import com.interviewhub.roadmap.dto.request.UpdateRoadmapTopicRequest;
import com.interviewhub.roadmap.dto.response.LearningRoadmapResponse;
import com.interviewhub.roadmap.dto.response.ProgressResponse;
import com.interviewhub.roadmap.service.LearningRoadmapService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/roadmaps")
@RequiredArgsConstructor
public class LearningRoadmapController {

    private final LearningRoadmapService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LearningRoadmapResponse create(
            @Valid @RequestBody CreateLearningRoadmapRequest request) {

        return service.create(request);
    }

    @GetMapping
    public List<LearningRoadmapResponse> getMyRoadmaps() {

        return service.getMyRoadmaps();
    }

    @GetMapping("/{roadmapId}")
    public LearningRoadmapResponse getById(
            @PathVariable UUID roadmapId) {

        return service.getById(roadmapId);
    }

    @PostMapping("/{roadmapId}/topics")
    public LearningRoadmapResponse addTopic(
            @PathVariable UUID roadmapId,
            @Valid @RequestBody CreateRoadmapTopicRequest request) {

        return service.addTopic(roadmapId, request);
    }

    @PatchMapping("/topics/{topicId}")
    public LearningRoadmapResponse updateTopic(
            @PathVariable UUID topicId,
            @Valid @RequestBody UpdateRoadmapTopicRequest request) {

        return service.updateTopic(topicId, request);
    }

    @GetMapping("/{roadmapId}/progress")
    public ProgressResponse getProgress(
            @PathVariable UUID roadmapId) {

        return service.getProgress(roadmapId);
    }

    @DeleteMapping("/{roadmapId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable UUID roadmapId) {

        service.delete(roadmapId);
    }
}
