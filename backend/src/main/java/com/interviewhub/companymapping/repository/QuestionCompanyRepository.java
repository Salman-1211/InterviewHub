package com.interviewhub.companymapping.repository;

import com.interviewhub.company.entity.Company;
import com.interviewhub.companymapping.entity.QuestionCompany;
import com.interviewhub.question.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface QuestionCompanyRepository
        extends JpaRepository<QuestionCompany, UUID> {

    List<QuestionCompany> findByCompany(Company company);

    List<QuestionCompany> findByQuestion(Question question);

    Optional<QuestionCompany> findByQuestionAndCompany(
            Question question,
            Company company
    );
    List<QuestionCompany> findByQuestion_Id(UUID questionId);

}
