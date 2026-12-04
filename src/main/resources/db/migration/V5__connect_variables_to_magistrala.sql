CREATE TYPE magistrala_direction AS ENUM ('input', 'output');

CREATE TABLE magistrala_variable
(
    magistrala_id BIGINT               NOT NULL REFERENCES magistrala (id) ON DELETE CASCADE,
    variable_id   BIGINT               NOT NULL REFERENCES variable (id) ON DELETE CASCADE,
    direction     magistrala_direction NOT NULL,
    PRIMARY KEY (magistrala_id, variable_id)
);

CREATE INDEX magistrala_variable_variable_id_idx ON magistrala_variable (variable_id);
