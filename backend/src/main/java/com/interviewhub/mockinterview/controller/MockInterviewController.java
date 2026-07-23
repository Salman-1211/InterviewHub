package com.interviewhub.mockinterview.controller;

import com.interviewhub.mockinterview.dto.request.CreateMockInterviewRequest;
import com.interviewhub.mockinterview.dto.response.MockInterviewResponse;
import com.interviewhub.mockinterview.service.MockInterviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/mock-interviews")
public class MockInterviewController {

    private final MockInterviewService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MockInterviewResponse create(
            @Valid @RequestBody CreateMockInterviewRequest request) {

        return service.create(request);
    }

    @GetMapping
    public List<MockInterviewResponse> getMyInterviews() {

        return service.getMyInterviews();
    }

    @GetMapping("/{id}")
    public MockInterviewResponse getById(
            @PathVariable UUID id) {

        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable UUID id) {

        service.delete(id);
    }

}
