package com.interviewhub.progress.mapper;


import com.interviewhub.progress.entity.UserQuestionProgress;
import com.interviewhub.progress.dto.response.UserQuestionProgressResponse;
import org.springframework.stereotype.Component;

@Component
public class UserQuestionProgressMapper {

    public UserQuestionProgressResponse toResponse(
            UserQuestionProgress progress) {

        return UserQuestionProgressResponse.builder()
                .id(progress.getId())
                .questionId(progress.getQuestion().getId())
                .status(progress.getStatus())
                .favorite(progress.getFavorite())
                .revisionCount(progress.getRevisionCount())
                .lastSolvedAt(progress.getLastSolvedAt())
                .build();
    }

}
