package com.interviewhub.job.dto.request;

import com.interviewhub.job.enums.ApplicationStatus;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateStatusRequest {

    @NotNull
    private ApplicationStatus applicationStatus;
}
