package com.interviewhub.discussion.entity;

import com.interviewhub.auth.entity.User;
import com.interviewhub.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "discussions")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Discussion extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    private String tags;

    @Builder.Default
    private Integer views = 0;

    @Builder.Default
    private Integer upvotes = 0;

    @OneToMany(
            mappedBy = "discussion",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @Builder.Default
    private List<DiscussionAnswer> answers = new ArrayList<>();
}
