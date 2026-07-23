package com.interviewhub.sheet.dto.request;

import lombok.Data;

@Data
public class UpdateSheetRequest {

    private String name;

    private String description;

    private String category;

    private Boolean active;
}
