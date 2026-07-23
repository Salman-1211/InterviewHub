package com.interviewhub.discussion.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateDiscussionRequest {

    @NotBlank
    private String title;

    @NotBlank
    private String content;

    private String tags;
}
