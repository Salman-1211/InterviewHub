package com.interviewhub.sheet.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateSheetRequest {

    @NotBlank
    private String name;

    private String description;

    private String category;
}
