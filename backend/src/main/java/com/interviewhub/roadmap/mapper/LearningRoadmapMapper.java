package com.interviewhub.roadmap.mapper;

import com.interviewhub.auth.entity.User;
import com.interviewhub.roadmap.dto.response.LearningRoadmapResponse;
import com.interviewhub.roadmap.dto.response.RoadmapTopicResponse;
import com.interviewhub.roadmap.entity.LearningRoadmap;
import com.interviewhub.roadmap.entity.RoadmapTopic;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class LearningRoadmapMapper {

    public LearningRoadmapResponse toResponse(
            LearningRoadmap roadmap,
            Integer progress) {

        User user = roadmap.getUser();

        return LearningRoadmapResponse.builder()
                .id(roadmap.getId())
                .userId(user.getId())
                .userName(user.getFirstName() + " " + user.getLastName())
                .title(roadmap.getTitle())
                .description(roadmap.getDescription())
                .targetDate(roadmap.getTargetDate())
                .completed(roadmap.getCompleted())
                .overallProgress(progress)
                .topics(
                        roadmap.getTopics()
                                .stream()
                                .map(this::toTopicResponse)
                                .collect(Collectors.toList())
                )
                .build();
    }

    private RoadmapTopicResponse toTopicResponse(
            RoadmapTopic topic) {

        return RoadmapTopicResponse.builder()
                .id(topic.getId())
                .topicName(topic.getTopicName())
                .description(topic.getDescription())
                .completed(topic.getCompleted())
                .completionPercentage(topic.getCompletionPercentage())
                .targetDate(topic.getTargetDate())
                .build();
    }
}
