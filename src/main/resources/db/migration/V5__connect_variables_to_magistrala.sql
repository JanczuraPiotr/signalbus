CREATE TABLE IF NOT EXISTS magistrala_variable
(
    magistrala_id BIGINT NOT NULL REFERENCES magistrala (id) ON DELETE CASCADE,
    variable_id BIGINT NOT NULL REFERENCES variable (id) ON DELETE CASCADE,
    PRIMARY KEY (magistrala_id, variable_id)
);
