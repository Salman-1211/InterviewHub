package com.interviewhub.job.entity;

import com.interviewhub.auth.entity.User;
import com.interviewhub.common.entity.BaseEntity;
import com.interviewhub.company.entity.Company;
import com.interviewhub.job.enums.ApplicationStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "job_applications")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JobApplication extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    @Column(nullable = false)
    private String jobTitle;

    private String recruiterName;

    private String recruiterEmail;

    private String recruiterPhone;

    @Column(columnDefinition = "TEXT")
    private String jobUrl;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ApplicationStatus applicationStatus;

    private LocalDateTime interviewDate;

    private BigDecimal expectedCtc;

    private BigDecimal offeredCtc;

    private String resumeVersion;

    @Column(columnDefinition = "TEXT")
    private String notes;
}
