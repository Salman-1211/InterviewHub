package com.interviewhub.progress.service.impl;

import com.interviewhub.auth.entity.User;
import com.interviewhub.auth.repository.UserRepository;
import com.interviewhub.auth.security.UserPrincipal;
import com.interviewhub.common.enums.QuestionStatus;
import com.interviewhub.common.exception.ResourceNotFoundException;
import com.interviewhub.progress.dto.request.UpdateFavoriteRequest;
import com.interviewhub.progress.dto.request.UpdateProgressRequest;
import com.interviewhub.progress.dto.response.UserQuestionProgressResponse;
import com.interviewhub.progress.entity.UserQuestionProgress;
import com.interviewhub.progress.mapper.UserQuestionProgressMapper;
import com.interviewhub.progress.repository.UserQuestionProgressRepository;
import com.interviewhub.progress.service.UserQuestionProgressService;
import com.interviewhub.question.entity.Question;
import com.interviewhub.question.repository.QuestionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class UserQuestionProgressServiceImpl
        implements UserQuestionProgressService {

    private final UserQuestionProgressRepository progressRepository;
    private final UserRepository userRepository;
    private final QuestionRepository questionRepository;
    private final UserQuestionProgressMapper progressMapper;

    @Override
    public UserQuestionProgressResponse updateProgress(
            UUID questionId,
            UpdateProgressRequest request) {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        UserPrincipal userPrincipal =
                (UserPrincipal) authentication.getPrincipal();

        User user = userRepository.findById(userPrincipal.getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Question not found"));

        UserQuestionProgress progress =
                progressRepository.findByUserAndQuestion(user, question)
                        .orElseGet(() -> {

                            UserQuestionProgress newProgress =
                                    UserQuestionProgress.builder()
                                            .user(user)
                                            .question(question)
                                            .build();

                            return newProgress;
                        });

        progress.setStatus(request.getStatus());

        if (request.getStatus() == QuestionStatus.COMPLETED) {

            progress.setLastSolvedAt(LocalDateTime.now());

        }

        UserQuestionProgress saved =
                progressRepository.save(progress);

        return progressMapper.toResponse(saved);
    }

    @Override
    public UserQuestionProgressResponse updateFavorite(
            UUID questionId,
            UpdateFavoriteRequest request) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        UserPrincipal userPrincipal =
                (UserPrincipal) authentication.getPrincipal();

        User user = userPrincipal.getUser();

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Question not found"));

        UserQuestionProgress progress =
                progressRepository.findByUserAndQuestion(user, question)
                        .orElseGet(() -> UserQuestionProgress.builder()
                                .user(user)
                                .question(question)
                                .build());

        progress.setFavorite(request.getFavorite());

        UserQuestionProgress saved =
                progressRepository.save(progress);

        return progressMapper.toResponse(saved);
    }
}
