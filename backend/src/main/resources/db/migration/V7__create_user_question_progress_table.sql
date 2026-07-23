CREATE TABLE user_question_progress
(
    id UUID PRIMARY KEY,

    user_id UUID NOT NULL,

    question_id UUID NOT NULL,

    status VARCHAR(30) NOT NULL,

    favorite BOOLEAN NOT NULL DEFAULT FALSE,

    revision_count INTEGER NOT NULL DEFAULT 0,

    last_solved_at TIMESTAMP,

    created_at TIMESTAMP NOT NULL,

    updated_at TIMESTAMP NOT NULL,

    CONSTRAINT fk_progress_user
        FOREIGN KEY (user_id)
        REFERENCES users(id),

    CONSTRAINT fk_progress_question
        FOREIGN KEY (question_id)
        REFERENCES questions(id),

    CONSTRAINT uk_progress
        UNIQUE(user_id, question_id)
);