package com.interviewhub.discussion.dto.response;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DiscussionAnswerResponse {

    private UUID id;

    private UUID userId;

    private String userName;

    private String answer;

    private Integer upvotes;
}
