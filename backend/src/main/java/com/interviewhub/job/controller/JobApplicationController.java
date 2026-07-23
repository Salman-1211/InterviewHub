package com.interviewhub.job.controller;

import com.interviewhub.job.dto.request.CreateJobApplicationRequest;
import com.interviewhub.job.dto.request.UpdateJobApplicationRequest;
import com.interviewhub.job.dto.request.UpdateStatusRequest;
import com.interviewhub.job.dto.response.JobApplicationResponse;
import com.interviewhub.job.enums.ApplicationStatus;
import com.interviewhub.job.service.JobApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/job-applications")
@RequiredArgsConstructor
public class JobApplicationController {

    private final JobApplicationService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public JobApplicationResponse create(
            @Valid @RequestBody CreateJobApplicationRequest request) {

        return service.create(request);
    }

    @GetMapping
    public List<JobApplicationResponse> getMyApplications() {

        return service.getMyApplications();
    }

    @GetMapping("/{id}")
    public JobApplicationResponse getById(
            @PathVariable UUID id) {

        return service.getById(id);
    }

    @PutMapping("/{id}")
    public JobApplicationResponse update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateJobApplicationRequest request) {

        return service.update(id, request);
    }

    @PatchMapping("/{id}/status")
    public JobApplicationResponse updateStatus(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateStatusRequest request) {

        return service.updateStatus(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable UUID id) {

        service.delete(id);
    }

    @GetMapping("/status/{status}")
    public List<JobApplicationResponse> getByStatus(
            @PathVariable ApplicationStatus status) {

        return service.getByStatus(status);
    }

    @GetMapping("/company/{companyId}")
    public List<JobApplicationResponse> getByCompany(
            @PathVariable UUID companyId) {

        return service.getByCompany(companyId);
    }
}
