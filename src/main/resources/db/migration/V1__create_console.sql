CREATE TABLE IF NOT EXISTS console
(
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    password VARCHAR(255) NOT NULL,
    created_at TIMESTAMPTZ(0) DEFAULT CURRENT_TIMESTAMP,
    last_login TIMESTAMPTZ(0)
);
