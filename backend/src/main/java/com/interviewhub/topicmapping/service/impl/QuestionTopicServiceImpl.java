package com.interviewhub.topicmapping.service.impl;

import com.interviewhub.common.exception.BadRequestException;
import com.interviewhub.common.exception.ResourceNotFoundException;
import com.interviewhub.question.entity.Question;
import com.interviewhub.question.repository.QuestionRepository;
import com.interviewhub.topic.entity.Topic;
import com.interviewhub.topic.repository.TopicRepository;
import com.interviewhub.topicmapping.dto.request.AssignTopicRequest;
import com.interviewhub.topicmapping.dto.response.QuestionTopicResponse;
import com.interviewhub.topicmapping.entity.QuestionTopic;
import com.interviewhub.topicmapping.mapper.QuestionTopicMapper;
import com.interviewhub.topicmapping.repository.QuestionTopicRepository;
import com.interviewhub.topicmapping.service.QuestionTopicService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class QuestionTopicServiceImpl
        implements QuestionTopicService {

    private final QuestionRepository questionRepository;
    private final TopicRepository topicRepository;
    private final QuestionTopicRepository repository;
    private final QuestionTopicMapper mapper;

    @Override
    public QuestionTopicResponse assignTopic(
            UUID questionId,
            AssignTopicRequest request) {

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Question not found."));

        Topic topic = topicRepository.findById(request.getTopicId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Topic not found."));

        repository.findByQuestionAndTopic(question, topic)
                .ifPresent(qt -> {
                    throw new BadRequestException("Topic already assigned.");
                });

        QuestionTopic entity = QuestionTopic.builder()
                .question(question)
                .topic(topic)
                .build();

        return mapper.toResponse(repository.save(entity));
    }

    @Override
    public List<QuestionTopicResponse> getTopics(UUID questionId) {

        return repository.findByQuestion_Id(questionId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public void removeTopic(
            UUID questionId,
            UUID topicId) {

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Question not found."));

        Topic topic = topicRepository.findById(topicId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Topic not found."));

        repository.deleteByQuestionAndTopic(question, topic);
    }
}
