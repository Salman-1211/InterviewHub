package com.interviewhub.job.mapper;

import com.interviewhub.auth.entity.User;
import com.interviewhub.company.entity.Company;
import com.interviewhub.job.dto.response.JobApplicationResponse;
import com.interviewhub.job.entity.JobApplication;
import org.springframework.stereotype.Component;

@Component
public class JobApplicationMapper {

    public JobApplicationResponse toResponse(JobApplication application) {

        Company company = application.getCompany();
        User user = application.getUser();

        return JobApplicationResponse.builder()
                .id(application.getId())
                .companyId(company.getId())
                .companyName(company.getName())
                .userId(user.getId())
                .userName(user.getFirstName() + " " + user.getLastName())
                .jobTitle(application.getJobTitle())
                .recruiterName(application.getRecruiterName())
                .recruiterEmail(application.getRecruiterEmail())
                .recruiterPhone(application.getRecruiterPhone())
                .jobUrl(application.getJobUrl())
                .applicationStatus(application.getApplicationStatus())
                .interviewDate(application.getInterviewDate())
                .expectedCtc(application.getExpectedCtc())
                .offeredCtc(application.getOfferedCtc())
                .resumeVersion(application.getResumeVersion())
                .notes(application.getNotes())
                .build();
    }
}
