package com.interviewhub.revision.mapper;

import com.interviewhub.revision.dto.response.RevisionScheduleResponse;
import com.interviewhub.revision.entity.RevisionSchedule;
import org.springframework.stereotype.Component;

@Component
public class RevisionScheduleMapper {

    public RevisionScheduleResponse toResponse(
            RevisionSchedule revision
    ) {

        return RevisionScheduleResponse.builder()
                .id(revision.getId())
                .questionId(revision.getQuestion().getId())
                .questionTitle(revision.getQuestion().getTitle())
                .revisionNumber(revision.getRevisionNumber())
                .nextRevisionDate(revision.getNextRevisionDate())
                .completed(revision.getCompleted())
                .build();

    }
}
