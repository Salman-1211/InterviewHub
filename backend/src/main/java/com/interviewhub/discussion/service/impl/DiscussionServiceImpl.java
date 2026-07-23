package com.interviewhub.discussion.service.impl;

import com.interviewhub.auth.entity.User;
import com.interviewhub.auth.security.SecurityUtils;
import com.interviewhub.discussion.dto.request.CreateAnswerRequest;
import com.interviewhub.discussion.dto.request.CreateDiscussionRequest;
import com.interviewhub.discussion.dto.request.VoteRequest;
import com.interviewhub.discussion.dto.response.DiscussionResponse;
import com.interviewhub.discussion.entity.Discussion;
import com.interviewhub.discussion.entity.DiscussionAnswer;
import com.interviewhub.discussion.entity.DiscussionVote;
import com.interviewhub.discussion.enums.VoteType;
import com.interviewhub.discussion.mapper.DiscussionMapper;
import com.interviewhub.discussion.repository.DiscussionRepository;
import com.interviewhub.discussion.repository.DiscussionVoteRepository;
import com.interviewhub.discussion.service.DiscussionService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class DiscussionServiceImpl implements DiscussionService {

    private final DiscussionRepository discussionRepository;
    private final DiscussionVoteRepository voteRepository;
    private final DiscussionMapper mapper;

    @Override
    public DiscussionResponse create(CreateDiscussionRequest request) {

        User user = SecurityUtils.getCurrentUser();

        Discussion discussion = Discussion.builder()
                .user(user)
                .title(request.getTitle())
                .content(request.getContent())
                .tags(request.getTags())
                .build();

        discussionRepository.save(discussion);

        return mapper.toResponse(discussion);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DiscussionResponse> getAll() {

        return discussionRepository.findAll()
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public DiscussionResponse getById(UUID id) {

        Discussion discussion = discussionRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Discussion not found"));

        discussion.setViews(discussion.getViews() + 1);

        return mapper.toResponse(discussion);
    }

    @Override
    public DiscussionResponse addAnswer(
            UUID discussionId,
            CreateAnswerRequest request) {

        Discussion discussion = discussionRepository.findById(discussionId)
                .orElseThrow(() ->
                        new EntityNotFoundException("Discussion not found"));

        User user = SecurityUtils.getCurrentUser();

        DiscussionAnswer answer = DiscussionAnswer.builder()
                .discussion(discussion)
                .user(user)
                .answer(request.getAnswer())
                .build();

        discussion.getAnswers().add(answer);

        discussionRepository.save(discussion);

        return mapper.toResponse(discussion);
    }

    @Override
    public DiscussionResponse vote(
            UUID discussionId,
            VoteRequest request) {

        Discussion discussion = discussionRepository.findById(discussionId)
                .orElseThrow(() ->
                        new EntityNotFoundException("Discussion not found"));

        User user = SecurityUtils.getCurrentUser();

        if (voteRepository.findByDiscussionAndUser(discussion, user).isPresent()) {
            throw new IllegalStateException("You already voted on this discussion.");
        }

        DiscussionVote vote = DiscussionVote.builder()
                .discussion(discussion)
                .user(user)
                .voteType(request.getVoteType())
                .build();

        voteRepository.save(vote);

        if (request.getVoteType() == VoteType.UPVOTE) {
            discussion.setUpvotes(discussion.getUpvotes() + 1);
        } else {
            discussion.setUpvotes(discussion.getUpvotes() - 1);
        }

        return mapper.toResponse(discussion);
    }

    @Override
    public void delete(UUID discussionId) {

        Discussion discussion = discussionRepository.findById(discussionId)
                .orElseThrow(() ->
                        new EntityNotFoundException("Discussion not found"));

        User user = SecurityUtils.getCurrentUser();

        if (!discussion.getUser().getId().equals(user.getId())) {
            throw new IllegalStateException(
                    "You can delete only your own discussion.");
        }

        discussionRepository.delete(discussion);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DiscussionResponse> search(String keyword) {

        return discussionRepository
                .findByTitleContainingIgnoreCase(keyword)
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }
}
