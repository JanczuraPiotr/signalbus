CREATE TABLE IF NOT EXISTS device
(
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name TEXT NOT NULL,
    description TEXT,
    console_id UUID NOT NULL REFERENCES console (id) ON DELETE CASCADE,
    used_at TIMESTAMPTZ(0)
);

CREATE INDEX IF NOT EXISTS device_console_id_idx ON device (console_id);
