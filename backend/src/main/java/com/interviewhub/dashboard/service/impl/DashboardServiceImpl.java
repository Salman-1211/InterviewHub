package com.interviewhub.dashboard.service.impl;


import com.interviewhub.auth.entity.User;
import com.interviewhub.auth.security.UserPrincipal;
import com.interviewhub.common.enums.Difficulty;
import com.interviewhub.common.enums.QuestionStatus;
import com.interviewhub.dashboard.dto.response.DashboardResponse;
import com.interviewhub.dashboard.service.DashboardService;
import com.interviewhub.progress.entity.UserQuestionProgress;
import com.interviewhub.progress.repository.UserQuestionProgressRepository;
import com.interviewhub.question.repository.QuestionRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DashboardServiceImpl implements DashboardService {

    private final QuestionRepository questionRepository;
    private final UserQuestionProgressRepository progressRepository;

    @Override
    public DashboardResponse getDashboard() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        UserPrincipal userPrincipal =
                (UserPrincipal) authentication.getPrincipal();

        User user = userPrincipal.getUser();

        long totalQuestions = questionRepository.count();

        List<UserQuestionProgress> progressList =
                progressRepository.findByUser(user);

        long solvedQuestions = progressList.stream()
                .filter(progress ->
                        progress.getStatus() == QuestionStatus.COMPLETED)
                .count();

        long attemptedQuestions = progressList.stream()
                .filter(progress ->
                        progress.getStatus() != QuestionStatus.NOT_STARTED)
                .count();

        long favoriteQuestions = progressList.stream()
                .filter(UserQuestionProgress::getFavorite)
                .count();

        long easySolved = progressList.stream()
                .filter(progress ->
                        progress.getStatus() == QuestionStatus.COMPLETED)
                .filter(progress ->
                        progress.getQuestion().getDifficulty() == Difficulty.EASY)
                .count();

        long mediumSolved = progressList.stream()
                .filter(progress ->
                        progress.getStatus() == QuestionStatus.COMPLETED)
                .filter(progress ->
                        progress.getQuestion().getDifficulty() == Difficulty.MEDIUM)
                .count();

        long hardSolved = progressList.stream()
                .filter(progress ->
                        progress.getStatus() == QuestionStatus.COMPLETED)
                .filter(progress ->
                        progress.getQuestion().getDifficulty() == Difficulty.HARD)
                .count();

        return DashboardResponse.builder()
                .totalQuestions(totalQuestions)
                .solvedQuestions(solvedQuestions)
                .attemptedQuestions(attemptedQuestions)
                .favoriteQuestions(favoriteQuestions)
                .easySolved(easySolved)
                .mediumSolved(mediumSolved)
                .hardSolved(hardSolved)
                .build();
    }
}
