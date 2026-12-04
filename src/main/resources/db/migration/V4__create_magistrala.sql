CREATE TABLE IF NOT EXISTS magistrala
(
    id          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name        TEXT NOT NULL,
    description TEXT,
    console_id  UUID NOT NULL REFERENCES console(id) ON DELETE CASCADE
);

CREATE INDEX magistrala_console_id_idx ON magistrala (console_id);
