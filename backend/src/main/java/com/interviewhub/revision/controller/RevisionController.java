package com.interviewhub.revision.controller;

import com.interviewhub.revision.dto.response.RevisionScheduleResponse;
import com.interviewhub.revision.service.RevisionScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
public class RevisionController {

    private final RevisionScheduleService service;

    @PostMapping("/questions/{questionId}/revision")
    @ResponseStatus(HttpStatus.CREATED)
    public RevisionScheduleResponse schedule(
            @PathVariable UUID questionId) {

        return service.schedule(questionId);
    }

    @GetMapping("/revision/today")
    public List<RevisionScheduleResponse> todayRevisions() {

        return service.todayRevisions();
    }

    @PutMapping("/revision/{revisionId}/complete")
    public RevisionScheduleResponse complete(
            @PathVariable UUID revisionId) {

        return service.complete(revisionId);
    }
}
