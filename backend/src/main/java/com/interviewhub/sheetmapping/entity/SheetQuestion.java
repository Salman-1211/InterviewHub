package com.interviewhub.sheetmapping.entity;

import com.interviewhub.common.entity.BaseEntity;
import com.interviewhub.question.entity.Question;
import com.interviewhub.sheet.entity.Sheet;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "sheet_questions",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"sheet_id","question_id"}
        )
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SheetQuestion extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sheet_id")
    private Sheet sheet;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id")
    private Question question;

    private Integer sequenceNumber;
}
