package com.interviewhub.job.service;

import com.interviewhub.job.dto.request.CreateJobApplicationRequest;
import com.interviewhub.job.dto.request.UpdateJobApplicationRequest;
import com.interviewhub.job.dto.request.UpdateStatusRequest;
import com.interviewhub.job.dto.response.JobApplicationResponse;
import com.interviewhub.job.enums.ApplicationStatus;

import java.util.List;
import java.util.UUID;

public interface JobApplicationService {

    JobApplicationResponse create(CreateJobApplicationRequest request);

    List<JobApplicationResponse> getMyApplications();

    JobApplicationResponse getById(UUID id);

    JobApplicationResponse update(
            UUID id,
            UpdateJobApplicationRequest request);

    JobApplicationResponse updateStatus(
            UUID id,
            UpdateStatusRequest request);

    void delete(UUID id);

    List<JobApplicationResponse> getByStatus(
            ApplicationStatus status);

    List<JobApplicationResponse> getByCompany(
            UUID companyId);
}
