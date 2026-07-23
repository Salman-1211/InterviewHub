CREATE TABLE discussions
(
    id UUID PRIMARY KEY,

    user_id UUID NOT NULL,

    title VARCHAR(255) NOT NULL,

    content TEXT NOT NULL,

    tags VARCHAR(255),

    views INT DEFAULT 0,

    upvotes INT DEFAULT 0,

    created_at TIMESTAMP,

    updated_at TIMESTAMP,

    CONSTRAINT fk_discussion_user
        FOREIGN KEY(user_id)
        REFERENCES users(id)
);

CREATE TABLE discussion_answers
(
    id UUID PRIMARY KEY,

    discussion_id UUID NOT NULL,

    user_id UUID NOT NULL,

    answer TEXT NOT NULL,

    upvotes INT DEFAULT 0,

    created_at TIMESTAMP,

    updated_at TIMESTAMP,

    CONSTRAINT fk_answer_discussion
        FOREIGN KEY(discussion_id)
        REFERENCES discussions(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_answer_user
        FOREIGN KEY(user_id)
        REFERENCES users(id)
);

CREATE TABLE discussion_votes
(
    id UUID PRIMARY KEY,

    discussion_id UUID NOT NULL,

    user_id UUID NOT NULL,

    vote_type VARCHAR(20) NOT NULL,

    created_at TIMESTAMP,

    updated_at TIMESTAMP,

    CONSTRAINT fk_vote_discussion
        FOREIGN KEY(discussion_id)
        REFERENCES discussions(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_vote_user
        FOREIGN KEY(user_id)
        REFERENCES users(id),

    CONSTRAINT uq_discussion_vote
        UNIQUE(discussion_id, user_id)
);