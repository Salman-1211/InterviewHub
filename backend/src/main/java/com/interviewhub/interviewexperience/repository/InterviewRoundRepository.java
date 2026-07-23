package com.interviewhub.interviewexperience.repository;



import com.interviewhub.interviewexperience.entity.InterviewExperience;
import com.interviewhub.interviewexperience.entity.InterviewRound;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface InterviewRoundRepository
        extends JpaRepository<InterviewRound, UUID> {

    List<InterviewRound> findByExperience(InterviewExperience experience);
}
