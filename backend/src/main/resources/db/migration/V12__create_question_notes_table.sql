CREATE TABLE question_notes
(
    id UUID PRIMARY KEY,

    user_id UUID NOT NULL,
    question_id UUID NOT NULL,

    notes TEXT NOT NULL,

    created_at TIMESTAMP,
    updated_at TIMESTAMP,

    CONSTRAINT fk_question_notes_user
        FOREIGN KEY(user_id)
        REFERENCES users(id),

    CONSTRAINT fk_question_notes_question
        FOREIGN KEY(question_id)
        REFERENCES questions(id),

    CONSTRAINT uq_question_notes
        UNIQUE(user_id, question_id)
);