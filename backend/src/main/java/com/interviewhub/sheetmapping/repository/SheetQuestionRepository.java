package com.interviewhub.sheetmapping.repository;

import com.interviewhub.question.entity.Question;
import com.interviewhub.sheet.entity.Sheet;
import com.interviewhub.sheetmapping.entity.SheetQuestion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SheetQuestionRepository
        extends JpaRepository<SheetQuestion, UUID> {

    List<SheetQuestion> findBySheet_IdOrderBySequenceNumber(UUID sheetId);

    Optional<SheetQuestion> findBySheetAndQuestion(
            Sheet sheet,
            Question question);

    void deleteBySheetAndQuestion(
            Sheet sheet,
            Question question);
}
