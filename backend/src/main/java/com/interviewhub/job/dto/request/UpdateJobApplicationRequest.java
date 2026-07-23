package com.interviewhub.job.dto.request;

import com.interviewhub.job.enums.ApplicationStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateJobApplicationRequest {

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
