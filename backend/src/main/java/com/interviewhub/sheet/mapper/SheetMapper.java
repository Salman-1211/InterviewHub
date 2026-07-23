package com.interviewhub.sheet.mapper;

import com.interviewhub.sheet.dto.response.SheetResponse;
import com.interviewhub.sheet.entity.Sheet;
import org.springframework.stereotype.Component;

@Component
public class SheetMapper {

    public SheetResponse toResponse(Sheet entity) {

        return SheetResponse.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .category(entity.getCategory())
                .active(entity.getActive())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
