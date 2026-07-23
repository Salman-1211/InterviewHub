CREATE TABLE question_company
(
    id UUID PRIMARY KEY,

    question_id UUID NOT NULL,

    company_id UUID NOT NULL,

    interview_round VARCHAR(50),

    frequency VARCHAR(50),

    last_asked_year INTEGER,

    created_at TIMESTAMP NOT NULL,

    updated_at TIMESTAMP NOT NULL,

    CONSTRAINT fk_question_company_question
        FOREIGN KEY (question_id)
        REFERENCES questions(id),

    CONSTRAINT fk_question_company_company
        FOREIGN KEY (company_id)
        REFERENCES companies(id),

    CONSTRAINT uk_question_company
        UNIQUE(question_id, company_id)
);