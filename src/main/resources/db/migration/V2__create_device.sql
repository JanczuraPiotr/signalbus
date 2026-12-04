CREATE TABLE IF NOT EXISTS device (
    id          UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    name        TEXT NOT NULL,
    description TEXT,
    console_id  UUID NOT NULL REFERENCES console(id) ON DELETE CASCADE
);

CREATE INDEX device_console_id_idx ON device (console_id);
