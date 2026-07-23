package com.interviewhub.sheet.entity;

import com.interviewhub.common.entity.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "sheets")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Sheet extends BaseEntity {

    private String name;

    private String description;

    private String category;

    private Boolean active;
}
