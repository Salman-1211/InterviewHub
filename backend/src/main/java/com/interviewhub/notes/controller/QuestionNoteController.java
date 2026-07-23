package com.interviewhub.notes.controller;

import com.interviewhub.notes.dto.request.QuestionNoteRequest;
import com.interviewhub.notes.dto.response.QuestionNoteResponse;
import com.interviewhub.notes.service.QuestionNoteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/questions")
@RequiredArgsConstructor
public class QuestionNoteController {

    private final QuestionNoteService service;

    @PutMapping("/{questionId}/notes")
    public QuestionNoteResponse save(
            @PathVariable UUID questionId,
            @Valid @RequestBody QuestionNoteRequest request) {

        return service.save(questionId, request);
    }

    @GetMapping("/{questionId}/notes")
    public QuestionNoteResponse get(
            @PathVariable UUID questionId) {

        return service.get(questionId);
    }

    @DeleteMapping("/{questionId}/notes")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable UUID questionId) {

        service.delete(questionId);
    }
}
