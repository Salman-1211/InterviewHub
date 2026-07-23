package com.interviewhub.revision.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Builder
public class RevisionScheduleResponse {

    private UUID id;

    private UUID questionId;

    private String questionTitle;

    private Integer revisionNumber;

    private LocalDate nextRevisionDate;

    private Boolean completed;
}
