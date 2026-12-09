DO $$
    BEGIN
        CREATE TYPE variable_type AS ENUM ('_bit_', '_int8_', '_uint8_', '_int16_', '_uint16_', '_int32_', '_uint32_');
    EXCEPTION
        WHEN duplicate_object THEN NULL;
    END $$;

DO $$
    BEGIN
        CREATE TYPE variable_direction AS ENUM ('input', 'output'); -- Kierunek danej w ramach urządzenia
    EXCEPTION
        WHEN duplicate_object THEN NULL;
    END $$;

CREATE TABLE IF NOT EXISTS variable
(
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    type variable_type not null default '_int8_',
    name TEXT NOT NULL,
    description TEXT,
    device_id UUID NOT NULL REFERENCES device (id) ON DELETE CASCADE,
    direction variable_direction NOT NULL,
    used_at TIMESTAMPTZ(0) DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS variable_device_id_idx ON variable (device_id);