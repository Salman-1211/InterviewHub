package com.interviewhub.companymapping.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class AssignCompanyRequest {

    @NotNull
    private UUID companyId;

    private String interviewRound;

    private String frequency;

    private Integer lastAskedYear;
}
