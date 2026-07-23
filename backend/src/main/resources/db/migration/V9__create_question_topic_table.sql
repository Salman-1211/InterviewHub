CREATE TABLE question_topic
(
    id UUID PRIMARY KEY,

    question_id UUID NOT NULL,

    topic_id UUID NOT NULL,

    created_at TIMESTAMP,

    updated_at TIMESTAMP,

    CONSTRAINT fk_question_topic_question
        FOREIGN KEY(question_id)
        REFERENCES questions(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_question_topic_topic
        FOREIGN KEY(topic_id)
        REFERENCES topics(id)
        ON DELETE CASCADE,

    CONSTRAINT uk_question_topic
        UNIQUE(question_id,topic_id)
);