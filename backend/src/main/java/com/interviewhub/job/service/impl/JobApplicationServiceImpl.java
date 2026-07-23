package com.interviewhub.job.service.impl;

import com.interviewhub.auth.entity.User;
import com.interviewhub.auth.security.SecurityUtils;
import com.interviewhub.company.entity.Company;
import com.interviewhub.company.repository.CompanyRepository;
import com.interviewhub.job.dto.request.CreateJobApplicationRequest;
import com.interviewhub.job.dto.request.UpdateJobApplicationRequest;
import com.interviewhub.job.dto.request.UpdateStatusRequest;
import com.interviewhub.job.dto.response.JobApplicationResponse;
import com.interviewhub.job.entity.JobApplication;
import com.interviewhub.job.enums.ApplicationStatus;
import com.interviewhub.job.mapper.JobApplicationMapper;
import com.interviewhub.job.repository.JobApplicationRepository;
import com.interviewhub.job.service.JobApplicationService;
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
public class JobApplicationServiceImpl
        implements JobApplicationService {

    private final JobApplicationRepository repository;
    private final CompanyRepository companyRepository;
    private final JobApplicationMapper mapper;

    @Override
    public JobApplicationResponse create(
            CreateJobApplicationRequest request) {

        Company company = companyRepository.findById(request.getCompanyId())
                .orElseThrow(() ->
                        new EntityNotFoundException("Company not found"));

        User currentUser = SecurityUtils.getCurrentUser();

        JobApplication application = JobApplication.builder()
                .user(currentUser)
                .company(company)
                .jobTitle(request.getJobTitle())
                .recruiterName(request.getRecruiterName())
                .recruiterEmail(request.getRecruiterEmail())
                .recruiterPhone(request.getRecruiterPhone())
                .jobUrl(request.getJobUrl())
                .applicationStatus(request.getApplicationStatus())
                .interviewDate(request.getInterviewDate())
                .expectedCtc(request.getExpectedCtc())
                .offeredCtc(request.getOfferedCtc())
                .resumeVersion(request.getResumeVersion())
                .notes(request.getNotes())
                .build();

        repository.save(application);

        return mapper.toResponse(application);
    }

    @Override
    @Transactional(readOnly = true)
    public List<JobApplicationResponse> getMyApplications() {

        User currentUser = SecurityUtils.getCurrentUser();

        return repository.findByUser_Id(currentUser.getId())
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public JobApplicationResponse getById(UUID id) {

        JobApplication application = findOwnedApplication(id);

        return mapper.toResponse(application);
    }

    @Override
    public JobApplicationResponse update(
            UUID id,
            UpdateJobApplicationRequest request) {

        JobApplication application = findOwnedApplication(id);

        if (request.getJobTitle() != null)
            application.setJobTitle(request.getJobTitle());

        if (request.getRecruiterName() != null)
            application.setRecruiterName(request.getRecruiterName());

        if (request.getRecruiterEmail() != null)
            application.setRecruiterEmail(request.getRecruiterEmail());

        if (request.getRecruiterPhone() != null)
            application.setRecruiterPhone(request.getRecruiterPhone());

        if (request.getJobUrl() != null)
            application.setJobUrl(request.getJobUrl());

        if (request.getApplicationStatus() != null)
            application.setApplicationStatus(request.getApplicationStatus());

        if (request.getInterviewDate() != null)
            application.setInterviewDate(request.getInterviewDate());

        if (request.getExpectedCtc() != null)
            application.setExpectedCtc(request.getExpectedCtc());

        if (request.getOfferedCtc() != null)
            application.setOfferedCtc(request.getOfferedCtc());

        if (request.getResumeVersion() != null)
            application.setResumeVersion(request.getResumeVersion());

        if (request.getNotes() != null)
            application.setNotes(request.getNotes());

        return mapper.toResponse(application);
    }

    @Override
    public JobApplicationResponse updateStatus(
            UUID id,
            UpdateStatusRequest request) {

        JobApplication application = findOwnedApplication(id);

        application.setApplicationStatus(
                request.getApplicationStatus());

        return mapper.toResponse(application);
    }

    @Override
    public void delete(UUID id) {

        JobApplication application = findOwnedApplication(id);

        repository.delete(application);
    }

    @Override
    @Transactional(readOnly = true)
    public List<JobApplicationResponse> getByStatus(
            ApplicationStatus status) {

        User currentUser = SecurityUtils.getCurrentUser();

        return repository.findByUser_IdAndApplicationStatus(
                        currentUser.getId(),
                        status)
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<JobApplicationResponse> getByCompany(
            UUID companyId) {

        User currentUser = SecurityUtils.getCurrentUser();

        return repository.findByUser_IdAndCompany_Id(
                        currentUser.getId(),
                        companyId)
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    private JobApplication findOwnedApplication(UUID id) {

        User currentUser = SecurityUtils.getCurrentUser();

        JobApplication application = repository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Job application not found"));

        if (!application.getUser().getId().equals(currentUser.getId())) {
            throw new IllegalStateException(
                    "You can access only your own job applications.");
        }

        return application;
    }
}
