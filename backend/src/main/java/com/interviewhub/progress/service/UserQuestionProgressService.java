package com.interviewhub.progress.service;

import com.interviewhub.progress.dto.request.UpdateFavoriteRequest;
import com.interviewhub.progress.dto.request.UpdateProgressRequest;
import com.interviewhub.progress.dto.response.UserQuestionProgressResponse;

import java.util.UUID;

public interface UserQuestionProgressService {

    UserQuestionProgressResponse updateProgress(
            UUID questionId,
            UpdateProgressRequest request);

    UserQuestionProgressResponse updateFavorite(
            UUID questionId,
            UpdateFavoriteRequest request);
}
