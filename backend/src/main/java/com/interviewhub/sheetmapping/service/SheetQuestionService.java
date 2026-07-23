package com.interviewhub.sheetmapping.service;

import com.interviewhub.sheetmapping.dto.request.AssignQuestionRequest;
import com.interviewhub.sheetmapping.dto.response.SheetQuestionResponse;

import java.util.List;
import java.util.UUID;

public interface SheetQuestionService {
    SheetQuestionResponse assignQuestion(
            UUID sheetId,
            AssignQuestionRequest request);

    List<SheetQuestionResponse> getQuestions(
            UUID sheetId);

    void removeQuestion(
            UUID sheetId,
            UUID questionId);
}
