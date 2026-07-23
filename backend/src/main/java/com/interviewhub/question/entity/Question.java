package com.interviewhub.question.entity;

import com.interviewhub.common.entity.BaseEntity;
import com.interviewhub.common.enums.Difficulty;
import com.interviewhub.common.enums.Platform;
import com.interviewhub.common.enums.QuestionType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "questions")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Question extends BaseEntity {

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false, unique = true, length = 250)
    private String slug;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Difficulty difficulty;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private QuestionType questionType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Platform platform;

    @Column(length = 500)
    private String problemUrl;

    @Column(length = 500)
    private String videoUrl;

    @Builder.Default
    @Column(nullable = false)
    private Boolean premium = false;

}
