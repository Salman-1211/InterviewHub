package com.interviewhub.interviewexperience.service.impl;

import com.interviewhub.auth.entity.User;
import com.interviewhub.auth.security.SecurityUtils;
import com.interviewhub.company.entity.Company;
import com.interviewhub.company.repository.CompanyRepository;
import com.interviewhub.interviewexperience.dto.request.CreateInterviewExperienceRequest;
import com.interviewhub.interviewexperience.dto.request.CreateInterviewRoundRequest;
import com.interviewhub.interviewexperience.dto.response.InterviewExperienceResponse;
import com.interviewhub.interviewexperience.entity.InterviewExperience;
import com.interviewhub.interviewexperience.entity.InterviewRound;
import com.interviewhub.interviewexperience.mapper.InterviewExperienceMapper;
import com.interviewhub.interviewexperience.repository.InterviewExperienceRepository;
import com.interviewhub.interviewexperience.service.InterviewExperienceService;
import jakarta.persistence.EntityNotFoundException;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class InterviewExperienceServiceImpl
        implements InterviewExperienceService {

    private final InterviewExperienceRepository repository;
    private final CompanyRepository companyRepository;
    private final InterviewExperienceMapper mapper;

    @Override
    public InterviewExperienceResponse create(
            CreateInterviewExperienceRequest request) {

        Company company = companyRepository.findById(request.getCompanyId())
                .orElseThrow(() ->
                        new EntityNotFoundException("Company not found"));

        User currentUser = SecurityUtils.getCurrentUser();

        InterviewExperience experience = InterviewExperience.builder()
                .company(company)
                .user(currentUser)
                .role(request.getRole())
                .experienceYears(request.getExperienceYears())
                .difficulty(request.getDifficulty())
                .result(request.getResult())
                .tips(request.getTips())
                .build();

        if (request.getRounds() != null) {

            for (CreateInterviewRoundRequest roundRequest : request.getRounds()) {

                InterviewRound round = InterviewRound.builder()
                        .experience(experience)
                        .roundName(roundRequest.getRoundName())
                        .description(roundRequest.getDescription())
                        .durationMinutes(roundRequest.getDurationMinutes())
                        .build();

                experience.getRounds().add(round);
            }
        }

        repository.save(experience);

        return mapper.toResponse(experience);
    }

    @Override
    @Transactional(readOnly = true)
    public List<InterviewExperienceResponse> getAll() {

        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<InterviewExperienceResponse> getByCompany(UUID companyId) {

        Company company = companyRepository.findById(companyId)
                .orElseThrow(() ->
                        new EntityNotFoundException("Company not found"));

        return repository.findByCompany(company)
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public InterviewExperienceResponse getById(UUID id) {

        InterviewExperience experience = repository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Interview experience not found"));

        return mapper.toResponse(experience);
    }

    @Override
    public void delete(UUID id) {

        InterviewExperience experience = repository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Interview experience not found"));

        User currentUser = SecurityUtils.getCurrentUser();

        if (!experience.getUser().getId().equals(currentUser.getId())) {
            throw new IllegalStateException("You can delete only your own interview experience.");
        }

        repository.delete(experience);
    }
}
