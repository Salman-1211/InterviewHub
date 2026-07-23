package com.interviewhub.question.mapper;

import com.interviewhub.question.dto.request.CreateQuestionRequest;
import com.interviewhub.question.dto.response.QuestionResponse;
import com.interviewhub.question.entity.Question;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;

@Component
public class QuestionMapper {

    public Question toEntity(CreateQuestionRequest request) {

        Question question = new Question();

        question.setTitle(request.getTitle());
        question.setSlug(request.getSlug());
        question.setDescription(request.getDescription());
        question.setDifficulty(request.getDifficulty());
        question.setQuestionType(request.getQuestionType());
        question.setPlatform(request.getPlatform());
        question.setProblemUrl(request.getProblemUrl());
        question.setVideoUrl(request.getVideoUrl());
        question.setPremium(request.getPremium());

        return question;
    }

    public QuestionResponse toResponse(Question question) {

        return QuestionResponse.builder()
                .id(question.getId())
                .title(question.getTitle())
                .slug(question.getSlug())
                .description(question.getDescription())
                .difficulty(question.getDifficulty())
                .questionType(question.getQuestionType())
                .platform(question.getPlatform())
                .problemUrl(question.getProblemUrl())
                .videoUrl(question.getVideoUrl())
                .premium(question.getPremium())
                .createdAt(question.getCreatedAt())
                .updatedAt(question.getUpdatedAt())
                .build();
    }
}
