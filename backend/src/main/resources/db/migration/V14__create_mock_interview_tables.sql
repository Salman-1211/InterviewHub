CREATE TABLE mock_interview
(
    id UUID PRIMARY KEY,

    user_id UUID NOT NULL,

    company_id UUID NOT NULL,

    difficulty VARCHAR(20),

    total_questions INT NOT NULL,

    created_at TIMESTAMP,

    updated_at TIMESTAMP,

    CONSTRAINT fk_mock_user
        FOREIGN KEY(user_id)
        REFERENCES users(id),

    CONSTRAINT fk_mock_company
        FOREIGN KEY(company_id)
        REFERENCES companies(id)
);

CREATE TABLE mock_interview_question
(
    id UUID PRIMARY KEY,

    mock_interview_id UUID NOT NULL,

    question_id UUID NOT NULL,

    created_at TIMESTAMP,

    updated_at TIMESTAMP,

    CONSTRAINT fk_mock_question
        FOREIGN KEY(mock_interview_id)
        REFERENCES mock_interview(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_question
        FOREIGN KEY(question_id)
        REFERENCES questions(id)
);