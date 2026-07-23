CREATE TABLE questions (

    id UUID PRIMARY KEY,

    title VARCHAR(200) NOT NULL,

    slug VARCHAR(250) NOT NULL UNIQUE,

    description TEXT,

    difficulty VARCHAR(30) NOT NULL,

    question_type VARCHAR(50) NOT NULL,

    platform VARCHAR(50) NOT NULL,

    problem_url VARCHAR(500),

    video_url VARCHAR(500),

    premium BOOLEAN NOT NULL DEFAULT FALSE,

    created_at TIMESTAMP,

    updated_at TIMESTAMP

);