package com.interviewhub.sheetmapping.controller;

import com.interviewhub.sheetmapping.dto.request.AssignQuestionRequest;
import com.interviewhub.sheetmapping.dto.response.SheetQuestionResponse;
import com.interviewhub.sheetmapping.service.SheetQuestionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/sheets")
@RequiredArgsConstructor
public class SheetQuestionController {

    private final SheetQuestionService service;

    @PostMapping("/{sheetId}/questions")
    public SheetQuestionResponse assignQuestion(
            @PathVariable UUID sheetId,
            @Valid @RequestBody AssignQuestionRequest request) {

        return service.assignQuestion(sheetId, request);
    }

    @GetMapping("/{sheetId}/questions")
    public List<SheetQuestionResponse> getQuestions(
            @PathVariable UUID sheetId) {

        return service.getQuestions(sheetId);
    }

    @DeleteMapping("/{sheetId}/questions/{questionId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeQuestion(
            @PathVariable UUID sheetId,
            @PathVariable UUID questionId) {

        service.removeQuestion(sheetId, questionId);
    }
}
