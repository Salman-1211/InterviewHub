CREATE TABLE sheets
(
    id UUID PRIMARY KEY,

    name VARCHAR(200) NOT NULL,

    description TEXT,

    category VARCHAR(100),

    active BOOLEAN DEFAULT TRUE,

    created_at TIMESTAMP,

    updated_at TIMESTAMP
);