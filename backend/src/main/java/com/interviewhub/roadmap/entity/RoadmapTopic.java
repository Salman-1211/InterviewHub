package com.interviewhub.roadmap.entity;


import com.interviewhub.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "roadmap_topics")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoadmapTopic extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "roadmap_id", nullable = false)
    private LearningRoadmap roadmap;

    @Column(nullable = false)
    private String topicName;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Builder.Default
    private Boolean completed = false;

    @Builder.Default
    private Integer completionPercentage = 0;

    private LocalDate targetDate;
}
