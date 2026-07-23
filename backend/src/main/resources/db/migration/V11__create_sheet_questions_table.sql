CREATE TABLE sheet_questions
(
    id UUID PRIMARY KEY,

    sheet_id UUID NOT NULL,

    question_id UUID NOT NULL,

    sequence_number INTEGER,

    created_at TIMESTAMP,

    updated_at TIMESTAMP,

    CONSTRAINT fk_sheet_question_sheet
        FOREIGN KEY(sheet_id)
        REFERENCES sheets(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_sheet_question_question
        FOREIGN KEY(question_id)
        REFERENCES questions(id)
        ON DELETE CASCADE,

    CONSTRAINT uk_sheet_question
        UNIQUE(sheet_id,question_id)
);