CREATE TABLE revision_schedule
(
    id UUID PRIMARY KEY,

    user_id UUID NOT NULL,

    question_id UUID NOT NULL,

    revision_number INT NOT NULL,

    next_revision_date DATE NOT NULL,

    completed BOOLEAN DEFAULT FALSE,

    created_at TIMESTAMP,

    updated_at TIMESTAMP,

    CONSTRAINT fk_revision_user
        FOREIGN KEY(user_id)
        REFERENCES users(id),

    CONSTRAINT fk_revision_question
        FOREIGN KEY(question_id)
        REFERENCES questions(id),

    CONSTRAINT uq_revision
        UNIQUE(user_id,question_id,revision_number)
);