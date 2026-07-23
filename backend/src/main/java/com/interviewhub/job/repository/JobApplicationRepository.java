package com.interviewhub.job.repository;

import com.interviewhub.job.entity.JobApplication;
import com.interviewhub.job.enums.ApplicationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface JobApplicationRepository
        extends JpaRepository<JobApplication, UUID> {

    List<JobApplication> findByUser_Id(UUID userId);

    List<JobApplication> findByUser_IdAndApplicationStatus(
            UUID userId,
            ApplicationStatus applicationStatus
    );

    List<JobApplication> findByUser_IdAndCompany_Id(
            UUID userId,
            UUID companyId
    );
}
