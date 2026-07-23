package com.interviewhub.topic.controller;

import com.interviewhub.topic.dto.request.CreateTopicRequest;
import com.interviewhub.topic.dto.request.UpdateTopicRequest;
import com.interviewhub.topic.dto.response.TopicResponse;
import com.interviewhub.topic.service.TopicService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/topics")
@RequiredArgsConstructor
public class TopicController {

    private final TopicService topicService;

    @PostMapping
    public TopicResponse create(
            @Valid @RequestBody CreateTopicRequest request) {

        return topicService.create(request);
    }

    @GetMapping
    public List<TopicResponse> getAll() {

        return topicService.getAll();
    }

    @PutMapping("/{id}")
    public TopicResponse update(
            @PathVariable UUID id,
            @RequestBody UpdateTopicRequest request) {

        return topicService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {

        topicService.delete(id);
    }
}
