package com.interviewhub.job.dto.request;

import com.interviewhub.job.enums.ApplicationStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateJobApplicationRequest {

    @NotNull
    private UUID companyId;

    @NotBlank
    private String jobTitle;

    private String recruiterName;

    private String recruiterEmail;

    private String recruiterPhone;

    private String jobUrl;

    @NotNull
    private ApplicationStatus applicationStatus;

    private LocalDateTime interviewDate;

    private BigDecimal expectedCtc;

    private BigDecimal offeredCtc;

    private String resumeVersion;

    private String notes;
}
