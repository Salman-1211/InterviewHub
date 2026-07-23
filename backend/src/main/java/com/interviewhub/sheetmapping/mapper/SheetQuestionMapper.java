package com.interviewhub.sheetmapping.mapper;

import com.interviewhub.sheetmapping.dto.response.SheetQuestionResponse;
import com.interviewhub.sheetmapping.entity.SheetQuestion;
import org.springframework.stereotype.Component;

@Component
public class SheetQuestionMapper {

    public SheetQuestionResponse toResponse(
            SheetQuestion entity) {

        return SheetQuestionResponse.builder()
                .id(entity.getId())
                .sheetId(entity.getSheet().getId())
                .questionId(entity.getQuestion().getId())
                .questionTitle(entity.getQuestion().getTitle())
                .sequenceNumber(entity.getSequenceNumber())
                .build();
    }
}
