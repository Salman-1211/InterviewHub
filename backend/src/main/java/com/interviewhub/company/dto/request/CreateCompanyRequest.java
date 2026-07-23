package com.interviewhub.company.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateCompanyRequest {

    @NotBlank(message = "Company name is required")
    private String name;

    private String logoUrl;

    private String website;

    private Boolean active = true;
}
