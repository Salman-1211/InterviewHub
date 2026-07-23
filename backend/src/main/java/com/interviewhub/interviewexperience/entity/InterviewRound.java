package com.interviewhub.interviewexperience.entity;

import com.interviewhub.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;


@Entity
@Table(name = "interview_rounds")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InterviewRound extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "experience_id", nullable = false)
    private InterviewExperience experience;

    @Column(nullable = false)
    private String roundName;



    @Column(columnDefinition = "TEXT")
    private String description;

    private Integer durationMinutes;
}
