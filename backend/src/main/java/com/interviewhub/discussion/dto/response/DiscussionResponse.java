package com.interviewhub.discussion.dto.response;

import lombok.*;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DiscussionResponse {

    private UUID id;

    private UUID userId;

    private String userName;

    private String title;

    private String content;

    private String tags;

    private Integer views;

    private Integer upvotes;

    private List<DiscussionAnswerResponse> answers;
}
