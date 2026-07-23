package com.interviewhub.notes.mapper;

import com.interviewhub.notes.dto.response.QuestionNoteResponse;
import com.interviewhub.notes.entity.QuestionNote;
import org.springframework.stereotype.Component;

@Component
public class QuestionNoteMapper {

    public QuestionNoteResponse toResponse(
            QuestionNote note
    ) {

        return QuestionNoteResponse.builder()
                .questionId(note.getQuestion().getId())
                .notes(note.getNotes())
                .build();

    }
}
