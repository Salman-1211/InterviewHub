CREATE TABLE learning_roadmaps
(
    id UUID PRIMARY KEY,

    user_id UUID NOT NULL,

    title VARCHAR(255) NOT NULL,

    description TEXT,

    target_date DATE,

    completed BOOLEAN DEFAULT FALSE,

    created_at TIMESTAMP,

    updated_at TIMESTAMP,

    CONSTRAINT fk_learning_user
        FOREIGN KEY(user_id)
        REFERENCES users(id)
);

CREATE TABLE roadmap_topics
(
    id UUID PRIMARY KEY,

    roadmap_id UUID NOT NULL,

    topic_name VARCHAR(255) NOT NULL,

    description TEXT,

    completed BOOLEAN DEFAULT FALSE,

    completion_percentage INT DEFAULT 0,

    target_date DATE,

    created_at TIMESTAMP,

    updated_at TIMESTAMP,

    CONSTRAINT fk_roadmap_topic
        FOREIGN KEY(roadmap_id)
        REFERENCES learning_roadmaps(id)
        ON DELETE CASCADE
);