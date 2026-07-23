package com.interviewhub.mockinterview.service;

import com.interviewhub.mockinterview.dto.request.CreateMockInterviewRequest;
import com.interviewhub.mockinterview.dto.response.MockInterviewResponse;

import java.util.List;
import java.util.UUID;

public interface MockInterviewService {

    MockInterviewResponse create(CreateMockInterviewRequest request);

    List<MockInterviewResponse> getMyInterviews();

    MockInterviewResponse getById(UUID id);

    void delete(UUID id);

}
