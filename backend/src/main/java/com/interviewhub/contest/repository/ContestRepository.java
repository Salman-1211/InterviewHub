package com.interviewhub.contest.repository;

import com.interviewhub.contest.entity.Contest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface ContestRepository
        extends JpaRepository<Contest, UUID> {

    List<Contest> findByStartTimeAfter(LocalDateTime time);

    List<Contest> findByStartTimeBeforeAndEndTimeAfter(
            LocalDateTime now1,
            LocalDateTime now2
    );

}
