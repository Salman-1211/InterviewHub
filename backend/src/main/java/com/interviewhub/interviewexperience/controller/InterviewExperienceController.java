package com.interviewhub.interviewexperience.controller;

import com.interviewhub.interviewexperience.dto.request.CreateInterviewExperienceRequest;
import com.interviewhub.interviewexperience.dto.response.InterviewExperienceResponse;
import com.interviewhub.interviewexperience.service.InterviewExperienceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/interview-experiences")
@RequiredArgsConstructor
public class InterviewExperienceController {

    private final InterviewExperienceService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InterviewExperienceResponse create(
            @Valid @RequestBody CreateInterviewExperienceRequest request) {

        return service.create(request);
    }

    @GetMapping
    public List<InterviewExperienceResponse> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public InterviewExperienceResponse getById(
            @PathVariable UUID id) {

        return service.getById(id);
    }

    @GetMapping("/company/{companyId}")
    public List<InterviewExperienceResponse> getByCompany(
            @PathVariable UUID companyId) {

        return service.getByCompany(companyId);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable UUID id) {

        service.delete(id);
    }
}
