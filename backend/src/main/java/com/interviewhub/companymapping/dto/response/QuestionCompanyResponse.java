package com.interviewhub.companymapping.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.util.UUID;

@Getter
@Builder
public class QuestionCompanyResponse {

    private UUID id;

    private UUID questionId;

    private UUID companyId;

    private String companyName;

    private String interviewRound;

    private String frequency;

    private Integer lastAskedYear;
}
