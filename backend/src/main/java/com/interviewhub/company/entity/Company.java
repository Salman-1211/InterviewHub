package com.interviewhub.company.entity;

import com.interviewhub.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "companies")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Company extends BaseEntity {

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(length = 500)
    private String logoUrl;

    @Column(length = 500)
    private String website;

    @Builder.Default
    @Column(nullable = false)
    private Boolean active = true;
}
