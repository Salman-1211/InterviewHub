package com.interviewhub.job.dto.response;

import com.interviewhub.job.enums.ApplicationStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JobApplicationResponse {

    private UUID id;

    private UUID companyId;

    private String companyName;

    private UUID userId;

    private String userName;

    private String jobTitle;

    private String recruiterName;

    private String recruiterEmail;

    private String recruiterPhone;

    private String jobUrl;

    private ApplicationStatus applicationStatus;

    private LocalDateTime interviewDate;

    private BigDecimal expectedCtc;

    private BigDecimal offeredCtc;

    private String resumeVersion;

    private String notes;
}
