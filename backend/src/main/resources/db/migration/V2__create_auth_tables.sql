CREATE TABLE roles
(
    id BIGSERIAL PRIMARY KEY,
    role_name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE users
(
    id UUID PRIMARY KEY,

    first_name VARCHAR(100) NOT NULL,

    last_name VARCHAR(100) NOT NULL,

    email VARCHAR(255) NOT NULL UNIQUE,

    password VARCHAR(255) NOT NULL,

    provider VARCHAR(30) NOT NULL,

    provider_id VARCHAR(255),

    enabled BOOLEAN NOT NULL,

    account_non_expired BOOLEAN NOT NULL,

    account_non_locked BOOLEAN NOT NULL,

    credentials_non_expired BOOLEAN NOT NULL,

    created_at TIMESTAMP,

    updated_at TIMESTAMP
);

CREATE TABLE user_roles
(
    user_id UUID NOT NULL,

    role_id BIGINT NOT NULL,

    PRIMARY KEY(user_id,role_id),

    CONSTRAINT fk_user
        FOREIGN KEY(user_id)
            REFERENCES users(id),

    CONSTRAINT fk_role
        FOREIGN KEY(role_id)
            REFERENCES roles(id)
);

CREATE TABLE refresh_tokens
(
    id UUID PRIMARY KEY,

    token VARCHAR(500) UNIQUE NOT NULL,

    expiry_date TIMESTAMP NOT NULL,

    revoked BOOLEAN NOT NULL,

    user_id UUID NOT NULL,

    CONSTRAINT fk_refresh_user
        FOREIGN KEY(user_id)
            REFERENCES users(id)
);