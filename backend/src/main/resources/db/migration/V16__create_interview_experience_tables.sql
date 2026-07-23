CREATE TABLE interview_experiences
(
    id UUID PRIMARY KEY,

    company_id UUID NOT NULL,

    user_id UUID NOT NULL,

    role VARCHAR(150) NOT NULL,

    experience_years NUMERIC(3,1),

    difficulty VARCHAR(30),

    result VARCHAR(30),

    tips TEXT,

    created_at TIMESTAMP,

    updated_at TIMESTAMP,

    CONSTRAINT fk_experience_company
        FOREIGN KEY(company_id)
        REFERENCES companies(id),

    CONSTRAINT fk_experience_user
        FOREIGN KEY(user_id)
        REFERENCES users(id)
);

CREATE TABLE interview_rounds
(
    id UUID PRIMARY KEY,

    experience_id UUID NOT NULL,

    round_name VARCHAR(100) NOT NULL,

    description TEXT,

    duration_minutes INT,

    created_at TIMESTAMP,

    updated_at TIMESTAMP,

    CONSTRAINT fk_round_experience
        FOREIGN KEY(experience_id)
        REFERENCES interview_experiences(id)
        ON DELETE CASCADE
);