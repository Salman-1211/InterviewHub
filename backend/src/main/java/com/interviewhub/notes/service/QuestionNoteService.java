package com.interviewhub.notes.service;

import com.interviewhub.notes.dto.request.QuestionNoteRequest;
import com.interviewhub.notes.dto.response.QuestionNoteResponse;

import java.util.UUID;

public interface QuestionNoteService {

    QuestionNoteResponse save(
            UUID questionId,
            QuestionNoteRequest request
    );

    QuestionNoteResponse get(
            UUID questionId
    );

    void delete(
            UUID questionId
    );

}
