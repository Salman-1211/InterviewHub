package com.interviewhub.topicmapping.controller;

import com.interviewhub.topicmapping.dto.request.AssignTopicRequest;
import com.interviewhub.topicmapping.dto.response.QuestionTopicResponse;
import com.interviewhub.topicmapping.service.QuestionTopicService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/questions")
@RequiredArgsConstructor
public class QuestionTopicController {

    private final QuestionTopicService service;

    @PostMapping("/{questionId}/topics")
    public QuestionTopicResponse assignTopic(
            @PathVariable UUID questionId,
            @Valid @RequestBody AssignTopicRequest request) {

        return service.assignTopic(questionId, request);
    }

    @GetMapping("/{questionId}/topics")
    public List<QuestionTopicResponse> getTopics(
            @PathVariable UUID questionId) {

        return service.getTopics(questionId);
    }

    @DeleteMapping("/{questionId}/topics/{topicId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeTopic(
            @PathVariable UUID questionId,
            @PathVariable UUID topicId) {

        service.removeTopic(questionId, topicId);
    }
    @GetMapping("/topic-test")
    public String test() {
        return "Topic Controller Working";
    }
}
