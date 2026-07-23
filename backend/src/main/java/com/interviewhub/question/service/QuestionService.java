package com.interviewhub.question.service;

import com.interviewhub.question.dto.request.CreateQuestionRequest;
import com.interviewhub.question.dto.request.QuestionSearchRequest;
import com.interviewhub.question.dto.response.QuestionResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface QuestionService {

    QuestionResponse createQuestion(CreateQuestionRequest request);

    Page<QuestionResponse> getQuestions(QuestionSearchRequest request);

}