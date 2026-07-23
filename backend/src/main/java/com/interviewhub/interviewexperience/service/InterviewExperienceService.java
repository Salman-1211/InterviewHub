package com.interviewhub.interviewexperience.service;

import com.interviewhub.interviewexperience.dto.request.CreateInterviewExperienceRequest;
import com.interviewhub.interviewexperience.dto.response.InterviewExperienceResponse;

import java.util.List;
import java.util.UUID;

public interface InterviewExperienceService {
    InterviewExperienceResponse create(CreateInterviewExperienceRequest request);

    List<InterviewExperienceResponse> getAll();

    List<InterviewExperienceResponse> getByCompany(UUID companyId);

    InterviewExperienceResponse getById(UUID id);

    void delete(UUID id);
}
