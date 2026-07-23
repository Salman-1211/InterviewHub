package com.interviewhub.companymapping.entity;

import com.interviewhub.common.entity.BaseEntity;
import com.interviewhub.company.entity.Company;
import com.interviewhub.question.entity.Question;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "question_company",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"question_id", "company_id"}
        )
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionCompany extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id", nullable = false)
    private Question question;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    private String interviewRound;

    private String frequency;

    private Integer lastAskedYear;
}
