package com.interviewhub.companymapping.controller;

import com.interviewhub.company.dto.response.CompanyResponse;
import com.interviewhub.companymapping.dto.request.AssignCompanyRequest;
import com.interviewhub.companymapping.dto.response.QuestionCompanyResponse;
import com.interviewhub.companymapping.service.QuestionCompanyService;
import jakarta.annotation.PostConstruct;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/questions")
@RequiredArgsConstructor
public class QuestionCompanyController {

    private final QuestionCompanyService service;

    @PostMapping("/{questionId}/companies")
    public QuestionCompanyResponse assignCompany(
            @PathVariable UUID questionId,
            @Valid @RequestBody AssignCompanyRequest request) {

        return service.assignCompany(questionId, request);
    }
    @PostConstruct
    public void init() {
        System.out.println("QuestionCompanyController Loaded");
    }
    @GetMapping("/{questionId}/companies")
    public List<QuestionCompanyResponse> getCompaniesByQuestion(
            @PathVariable UUID questionId) {

        return service.getCompaniesByQuestion(questionId);
    }

    @DeleteMapping("/{questionId}/companies/{companyId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeCompany(
            @PathVariable UUID questionId,
            @PathVariable UUID companyId) {

        service.removeCompany(questionId, companyId);
    }
}
