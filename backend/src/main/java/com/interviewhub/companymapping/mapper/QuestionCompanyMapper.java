package com.interviewhub.companymapping.mapper;

import com.interviewhub.companymapping.dto.response.QuestionCompanyResponse;
import com.interviewhub.companymapping.entity.QuestionCompany;
import org.springframework.stereotype.Component;

@Component
public class QuestionCompanyMapper {

    public QuestionCompanyResponse toResponse(
            QuestionCompany entity) {

        return QuestionCompanyResponse.builder()
                .id(entity.getId())
                .questionId(entity.getQuestion().getId())
                .companyId(entity.getCompany().getId())
                .companyName(entity.getCompany().getName())
                .interviewRound(entity.getInterviewRound())
                .frequency(entity.getFrequency())
                .lastAskedYear(entity.getLastAskedYear())
                .build();
    }
}
