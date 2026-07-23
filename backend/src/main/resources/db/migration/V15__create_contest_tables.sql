CREATE TABLE contests
(
    id UUID PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    description TEXT,
    start_time TIMESTAMP NOT NULL,
    end_time TIMESTAMP NOT NULL,
    duration_minutes INT NOT NULL,
    active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);

CREATE TABLE contest_questions
(
    id UUID PRIMARY KEY,
    contest_id UUID NOT NULL,
    question_id UUID NOT NULL,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,

    CONSTRAINT fk_contest_question_contest
        FOREIGN KEY (contest_id)
        REFERENCES contests(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_contest_question_question
        FOREIGN KEY (question_id)
        REFERENCES questions(id)
);

CREATE TABLE contest_registrations
(
    id UUID PRIMARY KEY,
    contest_id UUID NOT NULL,
    user_id UUID NOT NULL,
    score INT DEFAULT 0,
    solved_count INT DEFAULT 0,
    rank INT,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,

    CONSTRAINT fk_registration_contest
        FOREIGN KEY (contest_id)
        REFERENCES contests(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_registration_user
        FOREIGN KEY (user_id)
        REFERENCES users(id),

    CONSTRAINT uq_contest_user
        UNIQUE (contest_id, user_id)
);