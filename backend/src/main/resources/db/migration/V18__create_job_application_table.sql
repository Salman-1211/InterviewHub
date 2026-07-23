CREATE TABLE job_applications
(
    id UUID PRIMARY KEY,

    user_id UUID NOT NULL,

    company_id UUID NOT NULL,

    job_title VARCHAR(255) NOT NULL,

    recruiter_name VARCHAR(255),

    recruiter_email VARCHAR(255),

    recruiter_phone VARCHAR(30),

    job_url TEXT,

    application_status VARCHAR(50) NOT NULL,

    interview_date TIMESTAMP,

    expected_ctc DECIMAL(10,2),

    offered_ctc DECIMAL(10,2),

    resume_version VARCHAR(100),

    notes TEXT,

    created_at TIMESTAMP,

    updated_at TIMESTAMP,

    CONSTRAINT fk_job_user
        FOREIGN KEY(user_id)
        REFERENCES users(id),

    CONSTRAINT fk_job_company
        FOREIGN KEY(company_id)
        REFERENCES companies(id)
);