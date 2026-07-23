package com.interviewhub.interviewexperience.repository;

import com.interviewhub.company.entity.Company;
import com.interviewhub.interviewexperience.entity.InterviewExperience;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface InterviewExperienceRepository
        extends JpaRepository<InterviewExperience, UUID> {

    List<InterviewExperience> findByCompany(Company company);

    List<InterviewExperience> findByUser_Id(UUID userId);
}
