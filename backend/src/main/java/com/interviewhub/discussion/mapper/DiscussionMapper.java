package com.interviewhub.discussion.mapper;

import com.interviewhub.auth.entity.User;
import com.interviewhub.discussion.dto.response.DiscussionAnswerResponse;
import com.interviewhub.discussion.dto.response.DiscussionResponse;
import com.interviewhub.discussion.entity.Discussion;
import com.interviewhub.discussion.entity.DiscussionAnswer;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class DiscussionMapper {

    public DiscussionResponse toResponse(Discussion discussion) {

        User user = discussion.getUser();

        return DiscussionResponse.builder()
                .id(discussion.getId())
                .userId(user.getId())
                .userName(user.getFirstName() + " " + user.getLastName())
                .title(discussion.getTitle())
                .content(discussion.getContent())
                .tags(discussion.getTags())
                .views(discussion.getViews())
                .upvotes(discussion.getUpvotes())
                .answers(
                        discussion.getAnswers()
                                .stream()
                                .map(this::toAnswerResponse)
                                .collect(Collectors.toList())
                )
                .build();
    }

    private DiscussionAnswerResponse toAnswerResponse(
            DiscussionAnswer answer) {

        User user = answer.getUser();

        return DiscussionAnswerResponse.builder()
                .id(answer.getId())
                .userId(user.getId())
                .userName(user.getFirstName() + " " + user.getLastName())
                .answer(answer.getAnswer())
                .upvotes(answer.getUpvotes())
                .build();
    }
}
