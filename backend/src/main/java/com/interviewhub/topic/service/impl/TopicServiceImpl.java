package com.interviewhub.topic.service.impl;

import com.interviewhub.common.exception.BadRequestException;
import com.interviewhub.common.exception.ResourceNotFoundException;
import com.interviewhub.topic.dto.request.CreateTopicRequest;
import com.interviewhub.topic.dto.request.UpdateTopicRequest;
import com.interviewhub.topic.dto.response.TopicResponse;
import com.interviewhub.topic.entity.Topic;
import com.interviewhub.topic.mapper.TopicMapper;
import com.interviewhub.topic.repository.TopicRepository;
import com.interviewhub.topic.service.TopicService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TopicServiceImpl implements TopicService {

    private final TopicRepository topicRepository;
    private final TopicMapper topicMapper;

    @Override
    public TopicResponse create(CreateTopicRequest request) {

        if (topicRepository.existsByNameIgnoreCase(request.getName())) {
            throw new BadRequestException("Topic already exists.");
        }

        Topic topic = Topic.builder()
                .name(request.getName())
                .description(request.getDescription())
                .build();

        return topicMapper.toResponse(topicRepository.save(topic));
    }

    @Override
    public List<TopicResponse> getAll() {

        return topicRepository.findAll()
                .stream()
                .map(topicMapper::toResponse)
                .toList();
    }

    @Override
    public TopicResponse update(UUID id, UpdateTopicRequest request) {

        Topic topic = topicRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Topic not found."));

        if (request.getName() != null &&
                !request.getName().equalsIgnoreCase(topic.getName())) {

            if (topicRepository.existsByNameIgnoreCase(request.getName())) {
                throw new BadRequestException("Topic already exists.");
            }

            topic.setName(request.getName());
        }

        if (request.getDescription() != null) {
            topic.setDescription(request.getDescription());
        }

        return topicMapper.toResponse(topicRepository.save(topic));
    }

    @Override
    public void delete(UUID id) {

        Topic topic = topicRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Topic not found."));

        topicRepository.delete(topic);
    }
}
