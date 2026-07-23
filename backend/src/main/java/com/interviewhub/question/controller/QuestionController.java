package com.interviewhub.question.controller;

import com.interviewhub.question.dto.request.CreateQuestionRequest;
import com.interviewhub.question.dto.request.QuestionSearchRequest;
import com.interviewhub.question.dto.response.QuestionResponse;
import com.interviewhub.question.service.QuestionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/questions")
@RequiredArgsConstructor
public class QuestionController {

    private final QuestionService questionService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public QuestionResponse createQuestion(
            @Valid @RequestBody CreateQuestionRequest request) {

        return questionService.createQuestion(request);
    }


@GetMapping
public Page<QuestionResponse> getQuestions(QuestionSearchRequest request) {

    System.out.println("===== GET QUESTIONS API CALLED =====");

    return questionService.getQuestions(request);
}
}
