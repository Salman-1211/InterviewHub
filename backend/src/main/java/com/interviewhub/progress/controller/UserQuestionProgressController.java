package com.interviewhub.progress.controller;

import com.interviewhub.progress.dto.request.UpdateFavoriteRequest;
import com.interviewhub.progress.dto.request.UpdateProgressRequest;
import com.interviewhub.progress.dto.response.UserQuestionProgressResponse;
import com.interviewhub.progress.service.UserQuestionProgressService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/questions")
@RequiredArgsConstructor
public class UserQuestionProgressController {

    private final UserQuestionProgressService progressService;

    @PutMapping("/{questionId}/progress")
    public UserQuestionProgressResponse updateProgress(
            @PathVariable UUID questionId,
            @Valid @RequestBody UpdateProgressRequest request) {

        return progressService.updateProgress(questionId, request);
    }
//    @PutMapping("/{questionId}/favorite")
//    public UserQuestionProgressResponse updateFavorite(
//            @PathVariable UUID questionId,
//            @Valid @RequestBody UpdateFavoriteRequest request) {
//
//        return progressService.updateFavorite(questionId, request);
//    }
@PutMapping("/{questionId}/favorite")
public String updateFavorite(@PathVariable UUID questionId) {
    return "Favorite Working";
}

    @GetMapping("/hello")
    public String hello() {
        return "HELLO";
    }

    @PostMapping("/hello")
    public String helloPost() {
        return "POST HELLO";
    }
}
