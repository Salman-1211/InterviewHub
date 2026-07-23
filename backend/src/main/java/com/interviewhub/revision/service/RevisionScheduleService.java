package com.interviewhub.revision.service;

import com.interviewhub.revision.dto.response.RevisionScheduleResponse;

import java.util.List;
import java.util.UUID;

public interface RevisionScheduleService {

    RevisionScheduleResponse schedule(UUID questionId);

    List<RevisionScheduleResponse> todayRevisions();

    RevisionScheduleResponse complete(UUID revisionId);
}
